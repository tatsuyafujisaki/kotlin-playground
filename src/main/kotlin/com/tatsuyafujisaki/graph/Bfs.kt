package com.tatsuyafujisaki.graph

fun bfs(vertices: List<Iterable<Int>>, startVertex: Int): IntArray {
    val unknown = -1
    val distancesFromStartVertex = IntArray(vertices.size) { unknown }.also {
        it[startVertex] = 0
    }
    val verticesToVisit = ArrayDeque(listOf(startVertex))
    while (verticesToVisit.isNotEmpty()) {
        val vertex = verticesToVisit.removeFirst()
        for (neighbor in vertices[vertex]) {
            if (distancesFromStartVertex[neighbor] == unknown) {
                distancesFromStartVertex[neighbor] = distancesFromStartVertex[vertex] + 1
                verticesToVisit.addLast(neighbor)
            }
        }
    }
    return distancesFromStartVertex
}

private fun main() {
    val (vertexCount, edgeCount) = readln().split(' ').map(String::toInt)
    val undirectedGraph = List(vertexCount) { mutableSetOf<Int>() }
    repeat(edgeCount) {
        val (v1, v2) = readln().split(' ').map { it.toInt() - 1 } // converts to zero-based numbering.
        undirectedGraph[v1].add(v2)
        undirectedGraph[v2].add(v1)
    }
    val startVertex = readln().toInt() - 1 // converts to zero-based numbering.
    bfs(undirectedGraph, startVertex)
        .filterIndexed { i, _ ->
            i != startVertex
        }
        .joinToString(" ")
        .let(::println)
}
