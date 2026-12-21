package com.tatsuyafujisaki.data

object TreeUtil {
    data class Vertex(val ancestors: List<Int>, val children: List<Int>, val subtreeSum: Long) {
        val isRoot get() = ancestors.isEmpty()
        val depth get() = ancestors.size
        val isLeaf get() = children.isEmpty()
    }

    fun convertGraphToTree(graph: List<Collection<Int>>, data: List<Int>, root: Int): List<Vertex> {
        val ancestors = Array<List<Int>>(graph.size) { emptyList() }
        val vertices = Array<Vertex?>(graph.size) { null }

        fun visitVertex(id: Int, parent: Int) {
            ancestors[id] = if (parent == -1) emptyList() else listOf(parent) + ancestors[parent]
            val children = graph[id].filter { parent != it }
            for (child in children) visitVertex(child, id)
            vertices[id] = Vertex(
                ancestors[id],
                children,
                data[id] + children.sumOf { vertices[it]!!.subtreeSum }
            )
        }

        visitVertex(root, -1)
        return vertices.filterNotNull()
    }

    /** Faster variant of [convertGraphToTree] with more code. */
    fun fastConvertGraphToTree(graph: List<Collection<Int>>, data: List<Int>, root: Int): List<Vertex> {
        val ancestors = Array<List<Int>>(graph.size) { emptyList() }
        val vertices = Array<Vertex?>(graph.size) { null }

        fun visitVertex(id: Int, parent: Int) {
            ancestors[id] = listOf(parent) + ancestors[parent]
            val children = graph[id].filter { parent != it }
            for (child in children) visitVertex(child, id)
            vertices[id] = Vertex(
                ancestors[id],
                children,
                data[id] + children.sumOf { vertices[it]!!.subtreeSum }
            )
        }

        val rootChildren = graph[root].toList()
        for (child in rootChildren) visitVertex(child, root)
        vertices[root] = Vertex(
            ancestors[root],
            rootChildren,
            data[root] + rootChildren.sumOf { vertices[it]!!.subtreeSum }
        )

        return vertices.filterNotNull()
    }

    /** Finds the lowest common ancestor (LCA). */
    fun findLCA(ancestors: List<List<Int>>, vertex1: Int, vertex2: Int): Int {
        var v1 = vertex1
        var v2 = vertex2
        while (ancestors[v1].size != ancestors[v2].size) {
            if (ancestors[v1].size < ancestors[v2].size) {
                v2 = ancestors[v2].first()
            } else {
                v1 = ancestors[v1].first()
            }
        }
        while (v1 != v2) {
            v1 = ancestors[v1].first()
            v2 = ancestors[v2].first()
        }
        return v1
    }

    fun isParentChildRelationship(ancestors: List<List<Int>>, vertex1: Int, vertex2: Int) =
        findLCA(ancestors, vertex1, vertex2).let {
            it == vertex1 || it == vertex2
        }

    /**
     * Returns one or two roots of minimum-height tree(s).
     *
     * @see <a href="https://www.geeksforgeeks.org/roots-tree-gives-minimum-height/">Roots of a tree which give minimum height</a>
     */
    fun findRootOfMinHeightTree(graph: List<Collection<Int>>): Set<Int> {
        // Early return if the graph has only one vertex because the rest of findRootOfMinHeightTree() mistakenly returns an empty set in the scenario.
        if (graph.size == 1) return setOf(0)
        var remainingVertices = graph.size
        val degrees = graph.map { it.size }.toMutableList()
        val leaves = ArrayDeque(graph.indices.filter { graph[it].size == 1 })
        while (remainingVertices > 2) {
            val leafCount = leaves.size
            remainingVertices -= leaves.size
            repeat(leafCount) {
                val leaf = leaves.removeFirst()
                for (semiLeaf in graph[leaf]) {
                    degrees[semiLeaf]--
                    if (degrees[semiLeaf] == 1) leaves.addLast(semiLeaf)
                }
            }
        }
        return leaves.toSet()
    }

    fun List<Vertex>.getDescendants(i: Int): List<Int> {
        fun getDescendants(vertex: Vertex): List<Int> {
            if (vertex.children.isEmpty()) return emptyList()
            return vertex.children + vertex.children.flatMap { getDescendants(it) }
        }
        return getDescendants(this[i])
    }
}
