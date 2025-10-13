package online.afeibaili.message.model.dto

import online.afeibaili.message.model.entity.account.Account


/**
 * 账户前端对象
 *
 *@author AfeiBaili
 *@version 2025/10/5 14:41
 */

class AccountDto(val name: String, val token: String) {
    companion object {
        fun formAccount(account: Account): AccountDto {
            return AccountDto(account.name, account.token)
        }
    }
}