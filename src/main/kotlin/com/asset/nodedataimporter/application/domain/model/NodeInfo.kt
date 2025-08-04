package com.asset.nodedataimporter.application.domain.model

class NodeInfo (
    private var nodeId: Long,
    private var ip : String,
    private var port: Int,
    private var name : String,
    private var height: Long
){
    companion object {
        fun withId(
            nodeId: Long,
            ip: String,
            port: Int,
            name: String,
            height: Long
        ): NodeInfo {
            require(nodeId > 0)
            return NodeInfo(nodeId, ip, port, name, height);
        }
    }

    fun getNodeId() = this.nodeId;

    fun getIp() = this.ip;

    fun getPort() = this.port;

    fun getName() = this.name;

    fun getHeight() = this.height;
}

//archTech
//
//+ HEXA
//webflux + netty + reactor(Mono, Flux)
//
//vs
//
//webflux + netty + corountine(flow)
//
//
//
//MVC + undertow + webclinet(I/O non blocking)