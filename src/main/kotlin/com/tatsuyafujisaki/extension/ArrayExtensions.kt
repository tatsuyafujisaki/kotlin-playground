package com.tatsuyafujisaki.extension

import com.tatsuyafujisaki.util.Array2dUtil

fun IntArray.swap(i: Int, j: Int) {
    val temp = this[i]
    this[i] = this[j]
    this[j] = temp
}

fun IntArray.indexOfMin(): Int = indices.minBy { this[it] }

fun IntArray.indexOfMax(): Int = indices.maxBy { this[it] }

fun IntArray.medianByCountingSort(): Double {
    require(isNotEmpty()) { "Array must not be empty." }
    require(all { it >= 0 }) { "Elements must be non-negative." }

    val counts = IntArray(max() + 1)
    for (x in this) counts[x]++

    val lowerMid = (size - 1) / 2
    val upperMid = size / 2
    var seen = 0
    var lowerValue = -1
    for (value in counts.indices) {
        seen += counts[value]
        if (lowerValue == -1 && seen > lowerMid) lowerValue = value
        if (seen > upperMid) return (lowerValue.toDouble() + value) / 2.0
    }
    error("Unreachable")
}

fun IntArray.permute(): List<List<Int>> = toList().permute()

fun IntArray.permuteWithoutDuplicates(): List<List<Int>> = toList().permuteWithoutDuplicates()

fun Array<DoubleArray>.rowCount() = size

fun Array<DoubleArray>.columnCount() = first().size

fun Array<DoubleArray>.transpose(): Array<DoubleArray> =
    Array(columnCount()) { row -> DoubleArray(rowCount()) { column -> this[column][row] } }

fun Array<DoubleArray>.subMatrix(rowToExclude: Int, columnToExclude: Int): Array<DoubleArray> {
    val subMatrix = Array2dUtil.create2dDoubleArray(rowCount() - 1, columnCount() - 1)
    var subMatrixRow = 0
    for (matrixRow in indices) {
        if (matrixRow == rowToExclude) continue
        var subMatrixColumn = 0
        for (matrixColumn in first().indices) {
            if (matrixColumn == columnToExclude) continue
            subMatrix[subMatrixRow][subMatrixColumn] = this[matrixRow][matrixColumn]
            subMatrixColumn++
        }
        subMatrixRow++
    }
    return subMatrix
}

fun Array<DoubleArray>.multiply(x: Double): Array<DoubleArray> =
    Array(rowCount()) { row -> DoubleArray(columnCount()) { column -> x * this[row][column] } }

fun Array<DoubleArray>.multiply(matrix: Array<DoubleArray>): Array<DoubleArray> {
    require(columnCount() == matrix.rowCount())
    val result = Array2dUtil.create2dDoubleArray(size, matrix.columnCount())
    for (i in indices) {
        for (j in matrix.first().indices) {
            for (k in first().indices) {
                result[i][j] += this[i][k] * matrix[k][j]
            }
        }
    }
    return result
}

fun Array<DoubleArray>.inverse(): Array<DoubleArray> {
    require(isNotEmpty() && all { it.size == size }) { "Matrix must be non-empty and square." }

    fun Array<DoubleArray>.determinant(): Double = when (val n = rowCount()) {
        1 -> this[0][0]
        2 -> this[0][0] * this[1][1] - this[0][1] * this[1][0]
        else -> (0..<n).sumOf { column ->
            (if (column % 2 == 0) 1 else -1) * this[0][column] * subMatrix(0, column).determinant()
        }
    }

    fun Array<DoubleArray>.cofactor(): Array<DoubleArray> =
        Array(rowCount()) { row ->
            DoubleArray(columnCount()) { column ->
                (if ((row + column) % 2 == 0) 1 else -1) * subMatrix(row, column).determinant()
            }
        }

    val det = determinant()
    require(det != 0.0) { "Matrix is singular and cannot be inverted." }
    if (size == 1) return arrayOf(doubleArrayOf(1.0 / det))
    return cofactor().transpose().multiply(1.0 / det)
}

fun IntArray.printVertically() {
    forEach(::println)
}

fun LongArray.printVertically() {
    forEach(::println)
}

fun DoubleArray.printVertically() {
    forEach(::println)
}

fun Array<*>.printVertically() {
    forEach(::println)
}

fun IntArray.printHorizontally() {
    println(joinToString(" "))
}

fun LongArray.printHorizontally() {
    println(joinToString(" "))
}

fun DoubleArray.printHorizontally() {
    println(joinToString(" "))
}

fun Array<*>.printHorizontally() {
    println(joinToString(" "))
}

fun Array<IntArray>.printMatrix() {
    forEach { it.printHorizontally() }
}

fun Array<LongArray>.printMatrix() {
    forEach { it.printHorizontally() }
}

fun Array<DoubleArray>.printMatrix() {
    forEach { it.printHorizontally() }
}
