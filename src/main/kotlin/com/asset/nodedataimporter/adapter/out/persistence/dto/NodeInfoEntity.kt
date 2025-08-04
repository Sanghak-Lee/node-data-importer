package com.asset.nodedataimporter.adapter.out.persistence.dto

import org.springframework.data.relational.core.mapping.Table
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column

@Table(name = "NODE")
class NodeInfoEntity (
    @Id
    @Column("NODE_ID")
    val nodeId: Long,

    @Column("NAME")
    val name: String,

    @Column("IP")
    val ip: String,

    @Column("PORT")
    val port: Int,

    @Column("HEIGHT")
    val height: Long
)

