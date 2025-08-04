package com.asset.nodedataimporter.adapter.`in`.web.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.reactive.DispatcherHandler
import org.springframework.web.server.ServerWebExchange
import org.springframework.web.server.WebHandler
import org.springframework.web.server.adapter.WebHttpHandlerBuilder
import reactor.core.publisher.Mono

@Configuration
class CustomWebHandler {

    @Bean(name = [WebHttpHandlerBuilder.WEB_HANDLER_BEAN_NAME])
    fun customWebHandler(dispatcherHandler: DispatcherHandler): WebHandler {
        return WebHandler { exchange ->
            println("전처리")
            dispatcherHandler.handle(exchange).doOnTerminate { println("후처리") }
        }
    }
}
