package online.afeibaili.message

import online.afeibaili.message.model.entity.account.Account
import online.afeibaili.message.repository.impl.LocalRepository
import online.afeibaili.message.util.getToken
import online.afeibaili.message.websocket.util.logger
import java.io.File
import java.util.*

private val map = mutableMapOf<String, (String) -> Unit>(
    "--history" to { value ->
        runCatching {
            val bool: Boolean = value.toBoolean()
            Configs.history = bool
            logger.info("历史记录状态：${value}")
        }
    }
)

val account = Account()
val uuid: String = UUID.randomUUID().toString()

fun loadAccount() {
    map.put("--admin-account", { value ->
        account.name = value
    })
    map.put("--admin-password", { value ->
        account.password = value
    })
}

fun saveAccount() {
    account.token = getToken(account)
    if (File(LocalRepository.dataPath + "/admin/admin").exists()) return
    LocalRepository.writeFile(LocalRepository.dataPath + "/admin/admin", account.toAccountString())
}

fun passingArgs(array: Array<String>) {
    array.forEach { config ->
        loadAccount()
        val split: List<String> = config.split("=")
        if (split.size != 2) return@forEach
        val configName = split[0]
        val configValue = split[1]
        runCatching {
            map[configName]!!.invoke(configValue)
        }.onFailure {
            logger.error("不存在的配置：$configName")
        }
    }
    saveAccount()
}

object Configs {
    var history: Boolean = false
}