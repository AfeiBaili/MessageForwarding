package online.afeibaili.message.filter

import jakarta.servlet.Filter
import jakarta.servlet.FilterChain
import jakarta.servlet.ServletRequest
import jakarta.servlet.ServletResponse
import jakarta.servlet.annotation.WebFilter
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.stereotype.Component


/**
 * 前端跨域过滤器
 *
 *@author AfeiBaili
 *@version 2025/10/7 02:42
 */
//@WebFilter
//@Component
class CrossOriginFilter : Filter {
    override fun doFilter(
        request: ServletRequest?,
        response: ServletResponse?,
        chain: FilterChain,
    ) {
        val req: HttpServletRequest = request as HttpServletRequest
        val res: HttpServletResponse = response as HttpServletResponse

        var originString: String? = req.getHeader("Origin")
        if (originString != null) {
            originString = req.getHeader("Referer")
        }

        res.setHeader("Access-Control-Allow-Origin", originString)
        res.setHeader("Access-Control-Allow-Credentials", "true")

        chain.doFilter(req, res)
    }
}