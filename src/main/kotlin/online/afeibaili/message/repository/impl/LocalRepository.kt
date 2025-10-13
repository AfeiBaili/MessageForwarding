package online.afeibaili.message.repository.impl

import online.afeibaili.message.model.entity.account.Account
import online.afeibaili.message.repository.Storage
import online.afeibaili.message.websocket.util.logger
import org.springframework.stereotype.Repository
import java.io.File
import java.nio.charset.StandardCharsets
import java.util.*


/**
 * 本地存储库
 *
 *@author AfeiBaili
 *@version 2025/10/5 14:17
 */

@Repository
class LocalRepository : Storage {
    override fun getAdmins(): List<Account> {
        val adminString: List<String> = readFiles("$dataPath/admin")
        return adminString.map { it ->
            val split: List<String> = it.split("=")
            Account(split[0], split[1], split[2])
        }
    }

    override fun getUsers(): List<Account> {
        val userString: List<String> = readFiles("$dataPath/user")
        return userString.map { it ->
            val split: List<String> = it.split("=")
            Account(split[0], split[1], split[2])
        }
    }

    override fun saveUser(account: Account) {
        val uuid: String = UUID.randomUUID().toString()
        writeFile("$dataPath/user/$uuid", account.toAccountString())
    }

    override fun removeUser(name: String) {
        val dir = File("$dataPath/user")
        if (!dir.isDirectory) {
            dir.mkdirs()
            return
        }

        dir.listFiles()?.forEach { file ->
            val message: String = file.readText(Charsets.UTF_8)
            if (message.split("=")[0].equals(name)) {
                file.delete()
                logger.info("删除成功")
            }
        }
    }

    companion object {
        val dataPath = System.getProperty("user.dir") + "/data"

        fun writeFile(path: String, string: String) {
            val file = File(path)
            file.parentFile.mkdirs()
            file.writer(StandardCharsets.UTF_8).use { it ->
                it.write(string)
                it.flush()
            }
        }

        fun readFiles(direction: String): List<String> {
            val dir = File(direction)
            if (!dir.isDirectory) {
                dir.mkdirs()
                return ArrayList()
            }

            val list = mutableListOf<String>()
            val listFiles = dir.listFiles()
            listFiles?.forEach { file ->
                val message: String = file.readText(Charsets.UTF_8)
                list.add(message)
            }
            return list
        }
    }
}