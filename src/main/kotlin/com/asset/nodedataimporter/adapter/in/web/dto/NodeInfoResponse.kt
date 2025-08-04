package com.asset.nodedataimporter.adapter.`in`.web.dto

import com.asset.nodedataimporter.application.domain.model.NodeInfo
import reactor.core.publisher.Mono

data class NodeInfoResponse(
    val nodeId: Long,
    val ip: String,
    val port: Int,
    val name: String,
    val height: Long
) {
    companion object{
        fun from(nodeInfo: NodeInfo): Mono<NodeInfoResponse> = Mono.just(NodeInfoResponse(
            nodeId = nodeInfo.getNodeId(),
            ip = nodeInfo.getIp(),
            port = nodeInfo.getPort(),
            name = nodeInfo.getName(),
            height = nodeInfo.getHeight()
        ))
    }
}