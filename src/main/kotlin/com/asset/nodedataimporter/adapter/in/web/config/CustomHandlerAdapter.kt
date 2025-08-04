package com.asset.nodedataimporter.adapter.`in`.web.config

import com.asset.nodedataimporter.adapter.`in`.web.CustomHandler
import com.asset.nodedataimporter.adapter.`in`.web.NodeInfoHandler
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.reactive.HandlerAdapter
import org.springframework.web.reactive.HandlerResult
import org.springframework.web.server.ServerWebExchange
import reactor.core.publisher.Mono

@Configuration
class CustomHandlerAdapter(

) {
    @Bean
    fun getCustomHandlerAdapter(): HandlerAdapter {
        return object : HandlerAdapter {
            override fun supports(handler: Any): Boolean = handler is CustomHandler

            // handler를 실제로 실행하고 결과를 Mono<HandlerResult>로 감싼다
            override fun handle(exchange: ServerWebExchange, handler: Any): Mono<HandlerResult> {
                val myHandler = handler as CustomHandler
                return myHandler.handle(exchange)
                    .map { body ->
                        // HandlerResult를 만들어서 반환하면 WebFlux가 후속 처리함 (JSON으로 직렬화 등)
                        HandlerResult(handler, body, null)
                    }
            }
        }
    }
}