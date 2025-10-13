package online.afeibaili.message.controller

import online.afeibaili.message.model.dto.AccountDto
import online.afeibaili.message.model.entity.account.Account
import online.afeibaili.message.service.AccountService
import online.afeibaili.message.websocket.util.JSON
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.*


/**
 * 账户控制器
 *
 *@author AfeiBaili
 *@version 2025/10/5 14:10
 */

@CrossOrigin
@RestController
@RequestMapping("/account")
class AccountController {
    @Autowired
    lateinit var accountService: AccountService

    @PostMapping("/login/user")
    fun loginUser(@RequestBody account: Account): String {
        val acc: Account? = accountService.getAccount(account.name)
        if (acc == null) return "账户不存在"
        if (acc.password != account.password) return "密码不正确"

        return JSON.writeValueAsString(AccountDto.formAccount(acc))
    }

    @PostMapping("/login/admin")
    fun loginAdmin(@RequestBody account: Account): String {
        val acc: Account? = accountService.getAdmin(account.name)
        if (acc == null) return "管理员不存在"
        if (acc.password != account.password) return "密码不正确"

        return JSON.writeValueAsString(AccountDto.formAccount(acc))
    }

    @PostMapping("/create/user")
    fun createUser(@RequestBody account: Account): String {
        val acc: Account? = accountService.getAccount(account.name)
        if (acc != null) return "账户已存在"
        accountService.saveUser(account)

        return "成功"
    }

    @PostMapping("/delete/user")
    fun deleteUser(@RequestBody account: Account): String {
        val acc: Account? = accountService.getAccount(account.name)
        if (acc == null) return "用户不存在"
        accountService.deleteUser(account.name)

        return "删除成功"
    }

    @PostMapping("/login/user/auto")
    fun autoLogin(@RequestBody account: AccountDto): String {
        val acc: Account? = accountService.getAccount(account.name)
        if (acc == null) return "未知的账户"
        if (account.token != acc.token) return "校验错误"

        return "成功"
    }

    @PostMapping("/get/user/all")
    fun getAll(@RequestBody account: AccountDto): String {
        val acc: Account? = accountService.getAccount(account.name)
        if (acc == null) return "未知的账户"
        if (account.token != acc.token) return "校验错误"
        return JSON.writeValueAsString(accountService.getUsers())
    }
}