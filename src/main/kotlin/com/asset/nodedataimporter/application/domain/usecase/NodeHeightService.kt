package com.asset.nodedataimporter.application.domain.usecase

import com.asset.nodedataimporter.adapter.out.persistence.NodeInfoPersistenceAdapter
import com.asset.nodedataimporter.application.domain.model.NodeHeight
import com.asset.nodedataimporter.application.port.`in`.NodeInfoUsecase
import com.asset.nodedataimporter.application.port.out.NodeHeightPort
import com.asset.nodedataimporter.application.port.out.NodeInfoPort
import com.asset.nodedataimporter.application.domain.dto.NodeHeightRequest
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.context.annotation.ComponentScan
import org.springframework.stereotype.Service
import reactor.core.publisher.Flux


@Service
class NodeHeightService(
    @Qualifier("nodeWebClientAdapter")
    private val nodeHeightPort: NodeHeightPort,
) {
    fun getBlockchainNodeHeightByWebclient(nodeId : Long): Flux<NodeHeight> {
        val nodeHeightRequest = NodeHeightRequest("127.0.0.1",8080);
        return nodeHeightPort.getNodeHeight(nodeHeightRequest)
    }
}