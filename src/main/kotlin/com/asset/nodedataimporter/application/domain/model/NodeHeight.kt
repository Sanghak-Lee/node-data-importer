package com.asset.nodedataimporter.application.domain.model

class NodeHeight(
    private var nodeId: Long,
    private var height: Long
){
    companion object {
        fun withId(
            nodeId: Long,
            height: Long
        ): NodeHeight {
            require(nodeId > 0)
            return NodeHeight(nodeId, height);
        }
    }

    fun getNodeId() = this.nodeId;

    fun getHeight() = this.height;
}