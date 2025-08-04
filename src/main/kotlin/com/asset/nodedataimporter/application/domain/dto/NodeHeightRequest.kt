package com.asset.nodedataimporter.application.domain.dto

import com.asset.nodedataimporter.application.domain.model.NodeInfo
import reactor.core.publisher.Mono


data class NodeHeightRequest(
    val containerAddress: String,
    val containerPort: Int,
) {
    companion object {
        fun from(nodeInfo: NodeInfo) : Mono<NodeHeightRequest> = Mono.just(
            NodeHeightRequest(
            containerAddress = nodeInfo.getIp(),
            containerPort = 80
        )
        )
    }
}

