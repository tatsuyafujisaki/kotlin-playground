package com.tatsuyafujisaki.util

object Array2dUtil {
    fun create2dIntArray(rowCount: Int, columnCount: Int) = Array(rowCount) { IntArray(columnCount) }
    fun create2dDoubleArray(rowCount: Int, columnCount: Int) = Array(rowCount) { DoubleArray(columnCount) }

    fun Array<DoubleArray>.rowCount() = size
    fun Array<DoubleArray>.columnCount() = first().size

    fun Array<DoubleArray>.transpose(): Array<DoubleArray> =
        Array(columnCount()) { row -> DoubleArray(rowCount()) { column -> this[column][row] } }

    fun Array<DoubleArray>.subMatrix(rowToExclude: Int, columnToExclude: Int): Array<DoubleArray> {
        val subMatrix = create2dDoubleArray(rowCount() - 1, columnCount() - 1)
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
        val result = create2dDoubleArray(size, matrix.columnCount())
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
}
