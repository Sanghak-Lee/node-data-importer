package com.asset.nodedataimporter.application.port.`in`

import com.asset.nodedataimporter.application.domain.model.NodeInfo
import reactor.core.publisher.Mono

interface NodeInfoUsecase {
    fun getNodeInfo(nodeId: Long) : Mono<NodeInfo>
}