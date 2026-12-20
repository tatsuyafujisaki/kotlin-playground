package com.tatsuyafujisaki.graph

fun dfs(undirectedGraph: List<Set<Int>>, startVertex: Int) {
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
