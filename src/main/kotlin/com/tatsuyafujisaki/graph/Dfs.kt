package com.tatsuyafujisaki.graph

fun dfs(undirectedGraph: List<Iterable<Int>>, startVertex: Int) {
    val visited = BooleanArray(undirectedGraph.size)

    fun dfs(vertex: Int) {
        visited[vertex] = true
        for (neighbor in undirectedGraph[vertex]) {
            if (!visited[neighbor]) {
                dfs(neighbor)
            }
        }
    }

    dfs(startVertex)
}
