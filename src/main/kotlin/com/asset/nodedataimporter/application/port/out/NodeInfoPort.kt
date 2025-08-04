package com.asset.nodedataimporter.application.port.out

import com.asset.nodedataimporter.application.domain.model.NodeInfo
import reactor.core.publisher.Mono

interface NodeInfoPort {
    fun loadNodeInfo(nodeId: Long) : Mono<NodeInfo>
}