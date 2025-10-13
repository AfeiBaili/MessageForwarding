package online.afeibaili.message.model.entity.account


/**
 * 账户类
 *
 *@author AfeiBaili
 *@version 2025/10/5 14:22
 */

class Account() {
    var name: String = ""
    var password: String = ""
    var token: String = ""

    constructor(name: String, password: String, token: String) : this() {
        this.name = name
        this.password = password
        this.token = token
    }

    fun toAccountString(): String {
        return "$name=$password=$token"
    }
}