package com.asset.nodedataimporter.adapter.`in`.web.filter

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import org.springframework.core.annotation.Order
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.stereotype.Component
import org.springframework.web.server.ServerWebExchange
import org.springframework.web.server.WebFilter
import org.springframework.web.server.WebFilterChain
import reactor.core.publisher.Mono

@Component
@Order(-2) // 높은 우선순위로 등록
class GlobalExceptionFilter : WebFilter {

    override fun filter(exchange: ServerWebExchange, chain: WebFilterChain): Mono<Void> {
        return chain.filter(exchange)
            .onErrorResume { ex ->
                val errorBody = mapOf(
                    "code" to -1,
                    "message" to (ex.message ?: "Internal Server Error")
                )

                val bufferFactory = exchange.response.bufferFactory()
                val objectMapper = jacksonObjectMapper()
                val json = objectMapper.writeValueAsBytes(errorBody)

                exchange.response.statusCode = HttpStatus.INTERNAL_SERVER_ERROR
                exchange.response.headers.contentType = MediaType.APPLICATION_JSON

                exchange.response.writeWith(Mono.just(bufferFactory.wrap(json)))
            }
    }
}