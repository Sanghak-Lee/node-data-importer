package com.asset.nodedataimporter.application.domain.usecase

import com.asset.nodedataimporter.application.domain.model.NodeInfo
import com.asset.nodedataimporter.application.port.`in`.NodeInfoUsecase
import com.asset.nodedataimporter.application.port.out.NodeInfoPort
import com.asset.nodedataimporter.common.UseCase
import reactor.core.publisher.Mono


@UseCase
class NodeInfoService(
    private val nodeInfoPort: NodeInfoPort,
) : NodeInfoUsecase {
    override fun getNodeInfo(nodeId: Long): Mono<NodeInfo> {
        //비즈니스 도메인 로직
        val nodeInfo = nodeInfoPort.loadNodeInfo(nodeId);

        return nodeInfo
    }
}
