package online.afeibaili.message.util

import online.afeibaili.message.model.entity.account.Account
import java.security.MessageDigest

fun getToken(account: Account): String {
    val bytes: ByteArray = sha256(account.name + account.password + System.currentTimeMillis())
    val stringBuilder = StringBuilder()

    for (i in bytes.indices) {
        val hex: String = Integer.toHexString(0xFF and bytes[i].toInt())
        if (hex.length == 1) stringBuilder.append("0")
        stringBuilder.append(hex)
    }

    return stringBuilder.toString()
}

fun sha256(string: String): ByteArray {
    return MessageDigest.getInstance("sha256").digest(string.toByteArray())
}