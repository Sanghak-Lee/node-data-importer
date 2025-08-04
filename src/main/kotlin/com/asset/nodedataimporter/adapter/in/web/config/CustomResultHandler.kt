package com.asset.nodedataimporter.adapter.`in`.web.config

import org.springframework.http.MediaType
import org.springframework.stereotype.Component
import org.springframework.web.reactive.HandlerResult
import org.springframework.web.reactive.HandlerResultHandler
import org.springframework.web.reactive.function.server.HandlerStrategies
import org.springframework.web.reactive.function.server.ServerResponse
import org.springframework.web.reactive.result.view.ViewResolver
import org.springframework.web.server.ServerWebExchange
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import reactor.retry.DefaultContext

@Component
class CustomResultHandler : HandlerResultHandler {

    override fun supports(result: HandlerResult): Boolean {
        // Mono or Flux만 감쌀 것
        val body = result.returnValue
        return body is Mono<*> || body is Flux<*>
    }

    override fun handleResult(exchange: ServerWebExchange, result: HandlerResult): Mono<Void> {
        val body = result.returnValue

        val wrappedBody: Mono<Map<String, Any?>> = when (body) {
            is Mono<*> -> body.map { mapOf("code" to 0, "data" to it) }
            is Flux<*> -> body.collectList().map { mapOf("code" to 0, "data" to it) }
            else -> Mono.just(mapOf("code" to 0, "data" to body))
        }

        val responseMono = ServerResponse
            .ok()
            .contentType(MediaType.APPLICATION_JSON)
            .body(wrappedBody, Map::class.java)

        return responseMono.flatMap {
            it.writeTo(exchange, object : ServerResponse.Context {
                override fun messageWriters() = HandlerStrategies.withDefaults().messageWriters()
                override fun viewResolvers() = emptyList<ViewResolver>()
            })
        }
    }
}
