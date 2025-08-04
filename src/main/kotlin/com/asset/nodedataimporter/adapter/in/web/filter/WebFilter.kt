package com.asset.nodedataimporter.adapter.`in`.web.filter

import org.springframework.stereotype.Component
import org.springframework.web.server.ServerWebExchange
import org.springframework.web.server.WebFilter
import org.springframework.web.server.WebFilterChain
import reactor.core.publisher.Mono

@Component
class GlobalLoggingWebFilter : WebFilter {
    override fun filter(exchange: ServerWebExchange, chain: WebFilterChain): Mono<Void> {
        println("🌐 Global WebFilter - pre")
        return chain.filter(exchange).doOnTerminate {
            println("🌐 Global WebFilter - post")
        }
    }
}