package com.asset.nodedataimporter.adapter.out.persistence.repository

import com.asset.nodedataimporter.adapter.out.persistence.dto.NodeInfoEntity
import org.springframework.data.repository.reactive.ReactiveCrudRepository
import reactor.core.publisher.Mono

interface NodeInfoRepository : ReactiveCrudRepository<NodeInfoEntity, String>{
    fun findByNodeId(nodeId: Long): Mono<NodeInfoEntity>
    fun save(nodeInfoEntity: NodeInfoEntity): Mono<NodeInfoEntity>
}