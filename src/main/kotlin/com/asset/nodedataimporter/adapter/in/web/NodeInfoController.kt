package com.asset.nodedataimporter.adapter.`in`.web

import com.asset.nodedataimporter.adapter.`in`.web.dto.NodeInfoResponse
import com.asset.nodedataimporter.application.port.`in`.NodeInfoUsecase
import com.asset.nodedataimporter.common.WebAdapter
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import reactor.core.publisher.Mono

@WebAdapter
@RequestMapping("/api/v1/node")
class NodeInfoController(
    private val nodeInfoUsecase: NodeInfoUsecase,
) {
    @GetMapping("/{nodeId}")
    @ResponseStatus(HttpStatus.OK)
    fun nodeInfo(@PathVariable nodeId: Long): Mono<NodeInfoResponse> {
        return nodeInfoUsecase.getNodeInfo(nodeId).flatMap { nodeInfo ->
            NodeInfoResponse.from(nodeInfo)
        }
    }
}