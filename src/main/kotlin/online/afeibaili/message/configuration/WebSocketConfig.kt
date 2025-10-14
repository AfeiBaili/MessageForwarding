package online.afeibaili.message.configuration

import jakarta.servlet.ServletContext
import jakarta.websocket.server.ServerContainer
import online.afeibaili.message.websocket.MessageWebSocket
import org.springframework.boot.web.servlet.ServletContextInitializer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.socket.server.standard.ServerEndpointExporter


/**
 * WebSocket的配置项
 *
 *@author AfeiBaili
 *@version 2025/7/8 16:35
 */

@Configuration
class WebSocketConfig {

    @Bean
    fun serverEndpointExporter(): ServerEndpointExporter {
        return ServerEndpointExporter().apply {
            setAnnotatedEndpointClasses(
                MessageWebSocket::class.java,
            )
        }
    }

    @Bean
    fun initializer(): ServletContextInitializer {
        return ServletContextInitializer { servletContext: ServletContext? ->
            val serverContainer =
                servletContext!!.getAttribute("javax.websocket.server.ServerContainer") as ServerContainer?
            if (serverContainer != null) {
                serverContainer.defaultMaxTextMessageBufferSize = 1024 * 1024 // 1MB
                serverContainer.defaultMaxBinaryMessageBufferSize = 1024 * 1024 // 1MB
            }
        }
    }
}