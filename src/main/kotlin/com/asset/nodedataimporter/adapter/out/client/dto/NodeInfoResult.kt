package com.asset.nodedataimporter.adapter.out.client.dto

import com.asset.nodedataimporter.application.domain.model.NodeInfo

data class NodeInfoResult(
    val nodeId: Long,
    val ip: String,
    val port: Int,
    val name: String,
    val height: Long
) {
    fun toNodeInfo(): NodeInfo {
        return NodeInfo(
            nodeId,
            ip,
            port,
            name,
            height
        )
    }
}
