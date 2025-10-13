package online.afeibaili.message.service

import online.afeibaili.message.model.entity.account.Account
import org.springframework.stereotype.Service


/**
 * 账户逻辑层接口
 *
 *@author AfeiBaili
 *@version 2025/10/5 14:08
 */

@Service
interface AccountService {
    fun getAccount(name: String): Account?
    fun getAdmin(name: String): Account?
    fun deleteUser(name: String)
    fun saveUser(account: Account)
    fun getUsers(): List<Account>
}