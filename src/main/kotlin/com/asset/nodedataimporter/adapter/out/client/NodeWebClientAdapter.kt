package com.asset.nodedataimporter.adapter.out.client

import com.asset.nodedataimporter.adapter.out.client.dto.NodeHeightResult
import com.asset.nodedataimporter.adapter.out.client.dto.NodeInfoParam
import com.asset.nodedataimporter.adapter.out.client.dto.NodeInfoResult
import com.asset.nodedataimporter.application.domain.model.NodeHeight
import com.asset.nodedataimporter.application.domain.model.NodeInfo
import com.asset.nodedataimporter.application.port.out.NodeHeightPort
import com.asset.nodedataimporter.application.domain.dto.NodeHeightRequest
import com.asset.nodedataimporter.common.WebClientAdapter
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Flux

@WebClientAdapter
class NodeWebClientAdapter(
    @Qualifier("nodeWebClient")
    private val nodeWebClient: WebClient
) : NodeHeightPort {
    override fun getNodeHeight(nodeHeightRequest: NodeHeightRequest): Flux<NodeHeight> {
        //요청 URL 제작 with nodeHeightRequest
        return nodeWebClient.get()
            .uri("/{address}:{port}", nodeHeightRequest.containerAddress, nodeHeightRequest.containerPort)
            .retrieve()
            .bodyToFlux(NodeHeightResult::class.java)
            .map(NodeHeightResult::toNodeHeight)
            .doOnNext { println("✅ Response: $it") }
    }

    override fun getNodeInfo(nodeId: Long): Flux<NodeInfo> {
        return nodeWebClient.get()
            .uri("/node/{id}", nodeId)
            .retrieve()
            .bodyToFlux(NodeInfoResult::class.java)
            .map(NodeInfoResult::toNodeInfo)
            .doOnNext { println("✅ Response: $it") }
    }

    override fun saveNodeInfo(nodeInfoParam: NodeInfoParam): Flux<NodeInfo> {
        val nodeId = nodeInfoParam.nodeId
        return nodeWebClient.post()
            .uri("/node/{id}", nodeId)
            .bodyValue(nodeInfoParam)
            .retrieve()
            .bodyToFlux(NodeInfoResult::class.java)
            .map(NodeInfoResult::toNodeInfo)
            .doOnNext { println("Result: $it") }
    }
}
