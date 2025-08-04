package com.asset.nodedataimporter.adapter.`in`.web

import com.asset.nodedataimporter.adapter.`in`.web.dto.NodeInfoResponse
import com.asset.nodedataimporter.application.port.`in`.NodeInfoUsecase
import kotlinx.coroutines.reactive.collect
import org.springframework.stereotype.Component
import org.springframework.web.reactive.function.server.ServerRequest
import org.springframework.web.reactive.function.server.ServerResponse
import org.springframework.web.reactive.function.server.ServerResponse.ok
import reactor.core.publisher.Mono

@Component
class NodeInfoHandler(
    private val nodeInfoUsecase: NodeInfoUsecase
) {
    fun getNodeInfo(req: ServerRequest): Mono<ServerResponse> = ok()
        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
        .body(nodeInfoUsecase.getNodeInfo(req.pathVariable("nodeId").toLong()), NodeInfoResponse::class.java)
        .switchIfEmpty(ServerResponse.notFound().build())

}
