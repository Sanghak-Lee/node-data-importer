package com.asset.nodedataimporter.adapter.out.client.dto

import com.asset.nodedataimporter.application.domain.model.NodeHeight

data class NodeHeightResult(
    val nodeId: Long,
    val height: Long
) {
    fun toNodeHeight(): NodeHeight {
        return NodeHeight(
            nodeId,
            height
        )
    }
}
