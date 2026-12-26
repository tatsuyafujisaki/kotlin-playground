package com.tatsuyafujisaki.data

object TreeUtil {
    data class Vertex(
        val parent: Int,
        val depth: Int,
        val children: List<Int>,
        val subtreeSum: Long,
    ) {
        val isRoot get() = parent == -1
        val isLeaf get() = children.isEmpty()
    }

    fun convertGraphToTree(graph: List<Iterable<Int>>, data: List<Int>, root: Int): List<Vertex> {
        val vertices = arrayOfNulls<Vertex>(graph.size)

        fun visitVertex(id: Int, parent: Int, depth: Int) {
            val children = graph[id].filter { it != parent }
            for (child in children) visitVertex(child, id, depth + 1)
            vertices[id] = Vertex(
                parent = parent,
                depth = depth,
                children = children,
                subtreeSum = data[id] + children.sumOf { vertices[it]!!.subtreeSum },
            )
        }

        visitVertex(id = root, parent = -1, depth = 0)
        return List(graph.size) {
            requireNotNull(vertices[it]) { "Vertex $it is not reachable from root $root." }
        }
    }

    /** Finds the lowest common ancestor (LCA). */
    fun findLCA(vertices: List<Vertex>, vertex1: Int, vertex2: Int): Int {
        var v1 = vertex1
        var v2 = vertex2
        while (vertices[v1].depth != vertices[v2].depth) {
            if (vertices[v1].depth < vertices[v2].depth) {
                v2 = vertices[v2].parent
            } else {
                v1 = vertices[v1].parent
            }
        }
        while (v1 != v2) {
            v1 = vertices[v1].parent
            v2 = vertices[v2].parent
        }
        return v1
    }

    fun isParentChildRelationship(vertices: List<Vertex>, vertex1: Int, vertex2: Int) =
        findLCA(vertices, vertex1, vertex2).let {
            it == vertex1 || it == vertex2
        }

    /**
     * Returns one or two roots of minimum-height tree(s).
     *
     * See [Roots of a tree which give minimum height](https://www.geeksforgeeks.org/roots-tree-gives-minimum-height/).
     */
    fun findRootOfMinHeightTree(graph: List<Collection<Int>>): Set<Int> {
        // Early return if the graph has only one vertex because the rest of findRootOfMinHeightTree() mistakenly returns an empty set in the scenario.
        if (graph.size == 1) return setOf(0)
        var remainingVertices = graph.size
        val degrees = IntArray(graph.size) { graph[it].size }
        val leaves = ArrayDeque(graph.indices.filter { graph[it].size == 1 })
        while (remainingVertices > 2) {
            val leafCount = leaves.size
            remainingVertices -= leafCount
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

    fun getAncestors(vertices: List<Vertex>, vertex: Int): List<Int> =
        generateSequence(vertices[vertex].parent) { vertices[it].parent }
            .takeWhile { it != -1 }
            .toList()

    fun getDescendants(vertices: List<Vertex>, vertex: Int): List<Int> = buildList {
        fun visit(current: Int) {
            for (child in vertices[current].children) {
                add(child)
                visit(child)
            }
        }
        visit(vertex)
    }
}
