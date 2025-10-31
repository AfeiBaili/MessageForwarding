package online.afeibaili.message

import online.afeibaili.message.model.entity.account.Account
import online.afeibaili.message.util.getToken
import kotlin.test.Test


/**
 *
 *
 *@author AfeiBaili
 *@version 2025/10/5 15:25
 */

class TestFun {
    @Test
    fun testFun() {
        val listOf: MutableList<Int> = mutableListOf(1, 2, 3, 4, 5)
        listOf.let {
            it.removeIf { it % 2 == 0 }
        }
        println(listOf)
    }

}