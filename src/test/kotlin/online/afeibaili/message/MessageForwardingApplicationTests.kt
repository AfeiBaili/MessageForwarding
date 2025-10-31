package online.afeibaili.message

import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class MessageForwardingApplicationTests {

    @Test
    fun contextLoads() {

        val listOf: MutableList<Int> = mutableListOf(1, 2, 3, 4, 5)
        listOf.let {
            it.removeIf { it % 2 == 0 }
        }
        println(listOf)
    }

}
