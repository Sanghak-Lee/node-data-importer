package com.asset.nodedataimporter.application.port.out

import com.asset.nodedataimporter.adapter.out.client.dto.NodeInfoParam
import com.asset.nodedataimporter.application.domain.model.NodeHeight
import com.asset.nodedataimporter.application.domain.model.NodeInfo
import com.asset.nodedataimporter.application.domain.dto.NodeHeightRequest
import reactor.core.publisher.Flux

interface NodeHeightPort {
    fun getNodeHeight(nodeHeightRequest: NodeHeightRequest): Flux<NodeHeight>
    fun getNodeInfo(nodeId: Long): Flux<NodeInfo>
    fun saveNodeInfo(nodeInfoParam: NodeInfoParam): Flux<NodeInfo>
}
