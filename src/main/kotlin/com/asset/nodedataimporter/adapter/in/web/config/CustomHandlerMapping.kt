package com.asset.nodedataimporter.adapter.`in`.web.config

import com.asset.nodedataimporter.adapter.`in`.web.CustomHandler
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.reactive.HandlerMapping
import org.springframework.web.server.ServerWebExchange
import reactor.core.publisher.Mono

@Configuration
class CustomHandlerMapping(

) {
    @Bean
    fun customHandlerMapping(): HandlerMapping {
        return object : HandlerMapping {
            override fun getHandler(exchange: ServerWebExchange): Mono<Any> {
                val version = exchange.request.headers.getFirst("X-API-VERSION")
                return if (version == "v2") {
                    Mono.just(CustomHandler()) // RouterFunction or lambda 등 가능
                } else {
                    Mono.empty()
                }
            }
        }
    }
}