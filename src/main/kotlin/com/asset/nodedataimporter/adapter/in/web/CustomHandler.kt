package com.asset.nodedataimporter.adapter.`in`.web

import org.springframework.web.reactive.HandlerResult
import org.springframework.web.server.ServerWebExchange
import reactor.core.publisher.Mono


class CustomHandler {

    fun handle(exchange: ServerWebExchange): Mono<Any> {
        val nodeId = exchange.request.queryParams.getFirst("nodeId") ?: "unknown"
        val response = mapOf(
            "message" to "Handled by MyCustomHandler",
            "nodeId" to nodeId,
            "timestamp" to System.currentTimeMillis()
        )
        return Mono.just(response)
    }
}