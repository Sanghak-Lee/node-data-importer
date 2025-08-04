package com.asset.nodedataimporter.adapter.out.persistence

import com.asset.nodedataimporter.adapter.out.persistence.dto.NodeInfoEntity
import com.asset.nodedataimporter.adapter.out.persistence.repository.NodeInfoRepository
import com.asset.nodedataimporter.application.domain.model.NodeInfo
import com.asset.nodedataimporter.application.port.out.NodeInfoPort
import com.asset.nodedataimporter.common.PersistenceAdapter
import reactor.core.publisher.Mono

@PersistenceAdapter
class NodeInfoPersistenceAdapter(
    private val nodeInfoRepository: NodeInfoRepository
) : NodeInfoPort {
    override fun loadNodeInfo(nodeId: Long): Mono<NodeInfo> {
        return nodeInfoRepository.findByNodeId(nodeId)
            .flatMap { entity ->
                Mono.just(
                    NodeInfo(
                        nodeId = entity.nodeId,
                        ip = entity.ip,
                        port = entity.port,
                        name = entity.name,
                        height = entity.height
                    )
                )
            }
    }
//    override fun saveNodeInfo(nodeInfo: NodeInfo): Mono<NodeInfo> {
//        val nodeInfoEntity = nodeInfoRepository.save(
//            NodeInfoEntity(
//                nodeId = nodeInfo.getNodeId(),
//                ip = nodeInfo.getIp(),
//                port = nodeInfo.getPort(),
//                name = nodeInfo.getName(),
//                height = nodeInfo.getHeight()
//            )
//        )
//
//        //검증 로직?
//        return Mono.just(nodeInfo)
//
//    }
}
