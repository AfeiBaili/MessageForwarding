package online.afeibaili.message.repository

import online.afeibaili.message.model.entity.account.Account
import org.springframework.stereotype.Repository


/**
 * 存储接口
 *
 *@author AfeiBaili
 *@version 2025/10/5 14:16
 */

@Repository
interface Storage {
    fun getAdmins(): List<Account>
    fun getUsers(): List<Account>
    fun saveUser(account: Account)
    fun removeUser(name: String)
}