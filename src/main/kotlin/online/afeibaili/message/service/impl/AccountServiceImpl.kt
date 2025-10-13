package online.afeibaili.message.service.impl

import online.afeibaili.message.model.entity.account.Account
import online.afeibaili.message.repository.impl.LocalRepository
import online.afeibaili.message.service.AccountService
import online.afeibaili.message.util.getToken
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service


/**
 * 账户逻辑层实现
 *
 *@author AfeiBaili
 *@version 2025/10/5 14:09
 */

@Service
class AccountServiceImpl : AccountService {
    @Autowired
    lateinit var localRepository: LocalRepository

    override fun getAccount(name: String): Account? {
        val users: List<Account> = localRepository.getUsers()
        val filteredUsers: List<Account> = users.filter { it.name == name }
        val admins: List<Account> = localRepository.getAdmins()
        val filteredAdmins: List<Account> = admins.filter { it.name == name }

        if (filteredUsers.isEmpty() && filteredAdmins.isEmpty()) return null

        if (filteredUsers.isNotEmpty()) return filteredUsers[0]
        return filteredAdmins[0]
    }

    override fun getAdmin(name: String): Account? {
        val admins: List<Account> = localRepository.getAdmins()
        val filteredAdmins: List<Account> = admins.filter { it.name == name }

        if (filteredAdmins.isEmpty()) return null
        return filteredAdmins[0]
    }

    override fun deleteUser(name: String) {
        localRepository.removeUser(name)
    }

    override fun saveUser(account: Account) {
        account.token = getToken(account)
        localRepository.saveUser(account)
    }

    override fun getUsers(): List<Account> {
        return localRepository.getUsers()
    }
}