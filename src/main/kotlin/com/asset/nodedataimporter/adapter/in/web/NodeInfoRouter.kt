package com.asset.nodedataimporter.adapter.`in`.web

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.reactive.function.server.RouterFunction
import org.springframework.web.reactive.function.server.ServerResponse
import org.springframework.web.reactive.function.server.router


@Configuration
class NodeInfoRouter(
    private val nodeInfoHandler: NodeInfoHandler,
) {
    @Bean
    fun nodeInfoRoute(): RouterFunction<ServerResponse> = router {
        "/api/v2/node".nest {
            GET("/{nodeId}", nodeInfoHandler::getNodeInfo)
        }
    }
}

