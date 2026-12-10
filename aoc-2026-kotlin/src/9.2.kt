import java.io.File
import java.util.*

//class Shape(
//    val c: Char = '|',
//    val dI1: Int = -1,
//    val dI2: Int = 1,
//    val dJ1: Int = 0,
//    val dJ2: Int = 0,
//    val time: Int = 2,
//)
//
//val SHAPES = listOf(
//    Shape('|', -1, 1, 0, 0, 2),
//    Shape('-', 0, 0, -1, 1, 3),
//    Shape('F', 0, 1, 1, 0, 5),
//    Shape('7', 0, 1, -1, 0, 7),
//    Shape('L', -1, 0, 0, 1, 11),
//    Shape('J', -1, 0, 0, -1, 13),
//)
//
//val SHAPES_BY_CHAR = SHAPES.map { it.c to it }.toMap()
//
//fun isValidPos(matrix: MutableList<MutableList<Char>>, i: Int, j: Int): Boolean {
//    val n = matrix.size
//    val m = matrix[0].size
//    if (i < 0 || i == n || j < 0 || j == m) {
//        return false
//    }
//    return true
//}
//
//fun isEmptyCell(matrix: MutableList<MutableList<Char>>, i: Int, j: Int): Boolean {
//    if (!isValidPos(matrix, i, j)) {
//        return false
//    }
//    return (matrix[i][j] == '.')
//}
//
//fun getPipeNeighbours(matrix: MutableList<MutableList<Char>>, i: Int, j: Int): List<Pair<Int, Int>> {
//    if (!isValidPos(matrix, i, j)) {
//        return listOf()
//    }
//    if (matrix[i][j] == '.' || matrix[i][j] == '#') {
//        return listOf()
//    }
//    var ans = listOf<Pair<Int, Int>>()
//    ans += Pair(
//        i + (SHAPES_BY_CHAR[matrix[i][j]]?.dI1 ?: 0),
//        j + (SHAPES_BY_CHAR[matrix[i][j]]?.dJ1 ?: 0),
//    )
//    ans += Pair(
//        i + (SHAPES_BY_CHAR[matrix[i][j]]?.dI2 ?: 0),
//        j + (SHAPES_BY_CHAR[matrix[i][j]]?.dJ2 ?: 0),
//    )
//    return ans
//}
//
//fun isAllowedNeighbourPipe(matrix: MutableList<MutableList<Char>>, i: Int, j: Int, ni: Int, nj: Int): Boolean {
//    if (!isValidPos(matrix, i, j) || !isValidPos(matrix, ni, nj)) {
//        return false
//    }
//    if (matrix[i][j] != '.' || matrix[ni][nj] == '.' || matrix[ni][nj] == '#') {
//        return false
//    }
//    return getPipeNeighbours(matrix, ni, nj).contains(Pair(i, j))
//}
//
//fun shapesPossibleToPlace(matrix: MutableList<MutableList<Char>>, i: Int, j: Int): List<Shape> {
//    if (!isEmptyCell(matrix, i, j)) {
//        return listOf()
//    }
//    var ans = listOf<Shape>()
//    for (shape in SHAPES) {
//        if (
//            isEmptyCell(matrix, i + shape.dI1, j + shape.dJ1)
//            && isEmptyCell(matrix, i + shape.dI2, j + shape.dJ2)
//        ) {
//            ans += shape
//        } else if (
//            isEmptyCell(matrix, i + shape.dI1, j + shape.dJ1)
//            && isAllowedNeighbourPipe(matrix, i, j,i + shape.dI2, j + shape.dJ2)
//        ) {
//            ans += shape
//        } else if (
//            isAllowedNeighbourPipe(matrix, i, j,i + shape.dI1, j + shape.dJ1)
//            && isEmptyCell(matrix, i + shape.dI2, j + shape.dJ2)
//        ) {
//            ans += shape
//        } else if (
//            isAllowedNeighbourPipe(matrix, i, j,i + shape.dI1, j + shape.dJ1)
//            && isAllowedNeighbourPipe(matrix, i, j, i + shape.dI2, j + shape.dJ2)
//        ) {
//            ans += shape
//        }
//    }
////    println("" + i + " " + j + " shapes possible to place " + ans.map { it.c })
//    // filter out shapes that break other neighbours
//    val diffs = listOf(Pair(-1, 0), Pair(0, 1), Pair(1, 0), Pair(0, -1))
//    var answer = listOf<Shape>()
//    for (candidateShape in ans) {
//        val candidateShapeDiffs = listOf(
//            Pair(candidateShape.dI1, candidateShape.dJ1),
//            Pair(candidateShape.dI2, candidateShape.dJ2),
//        )
//        var neighbourBreaks = false
//        for (diff in diffs) {
//            val diffI = diff.first
//            val diffJ = diff.second
//            if (!candidateShapeDiffs.contains(diff)) {
//                if (getPipeNeighbours(matrix, i + diffI, j + diffJ).contains(Pair(i, j))) {
//                    neighbourBreaks = true
//                    break
//                }
//            }
//        }
//        if (!neighbourBreaks) {
//            answer += candidateShape
//        }
//    }
////    println("" + i + " " + j + " shapes possible to place after filtering out bad ones " + ans.map { it.c })
//    return answer
//}
//
//fun fillMatrix(matrix: MutableList<MutableList<Char>>): Int {
//    val n = matrix.size
//    val m = matrix[0].size
//    var k = 0
//    for (i in 0..<n) {
//        for (j in 0..<m) {
//            val possibleShapes = shapesPossibleToPlace(matrix, i, j)
//            if (possibleShapes.size == 1) {
//                matrix[i][j] = possibleShapes[0].c
//                k ++
//            }
//        }
//    }
//    return k
//}
//
//fun positionFactor(i: Int, j: Int): Long {
//    var factor: Long = 1
//    factor += i
//    factor += j * 1000
//    return factor
//}
//
//fun matrixPrice(matrix: MutableList<MutableList<Char>>): Long {
//    val PRICES = mutableMapOf<Char, Int>()
//    for (shape in SHAPES) {
//        PRICES[shape.c] = shape.time
//    }
//    val n = matrix.size
//    val m = matrix[0].size
//    var ans: Long = 0
//    for (i in 0..<n) {
//        for (j in 0..<m) {
//            if (!isEmptyCell(matrix, i, j) && matrix[i][j] != '#') {
//                ans += (PRICES[matrix[i][j]] ?: 0) * positionFactor(i, j)
//            }
//        }
//    }
//    return ans
//}
//

fun clearConsole() {
    print("\u001b[H\u001b[2J")
    System.out.flush()
}

fun printMatrixWithClearConsole(matrix: MutableList<MutableList<Char>>) {
    clearConsole()
    for (row in matrix) {
        println(row.joinToString(""))
    }
    Thread.sleep(5)
}

var originalMatrix = mutableListOf<MutableList<Char>>()
val pipeExitMap = mutableMapOf<Pair<Pair<Int, Int>, Pair<Int, Int>>, Pair<Pair<Int, Int>, Pair<Int, Int>>>()

fun dfsIntoPipe(matrix: MutableList<MutableList<Char>>, i: Int, j: Int, prevI: Int, prevJ: Int): Pair<Pair<Int,Int>, Pair<Int,Int>> {
    val mapKey = Pair(Pair(i, j), Pair(prevI, prevJ))
    if (pipeExitMap.containsKey(mapKey)) {
        return pipeExitMap[mapKey] ?: Pair(Pair(-1, -1), Pair(-1, -1))
    }
    if (matrix[i][j] == '.') {
        val ans = Pair(Pair(i, j), Pair(prevI, prevJ))
        pipeExitMap[mapKey] = ans
        return ans
    }
    for ((first, second) in getPipeNeighbours(matrix, i, j)) {
        if (Pair(first, second) != Pair(prevI, prevJ)) {
            val ans = dfsIntoPipe(matrix, first, second, i, j)
            pipeExitMap[mapKey] = ans
            return ans
        }
    }
    return Pair(Pair(-1, -1), Pair(-1, -1))
}

fun dfs(matrix: MutableList<MutableList<Char>>, visited: MutableList<MutableList<Boolean>>, i: Int, j: Int, prevI: Int, prevJ: Int, k: Int): Long {
//    println("dfs " + i + " " + j + " from " + prevI + " " + prevJ)
//    println("matrix " + i + " " + j + " " + matrix[i][j])
    printMatrixWithClearConsole(matrix)
    if (!isValidPos(matrix, i, j)) {
        return -1
    }
    if (visited[i][j]) {
        return -1
    }
//    println("k = " + k)
    visited[i][j] = true
    if (matrix[i][j] == '#') {
        return -1
    }
    if (matrix[i][j] == '.') {
        for (candidateShape in shapesPossibleToPlace(matrix, i, j)) {
            matrix[i][j] = candidateShape.c
            if (k == 1) {
                return matrixPrice(matrix)
            }
            var dfsResult: Long = -1
            if (Pair(i + candidateShape.dI1, j + candidateShape.dJ1) != Pair(prevI, prevJ)) {
                dfsResult = dfs(matrix, visited, i + candidateShape.dI1, j + candidateShape.dJ1, i, j, k - 1)
            } else if (Pair(i + candidateShape.dI2, j + candidateShape.dJ2) != Pair(prevI, prevJ)) {
                dfsResult = dfs(matrix, visited, i + candidateShape.dI2, j + candidateShape.dJ2, i, j, k - 1)
            }
            if (dfsResult >= 0) {
                return dfsResult
            }
            matrix[i][j] = '.'
        }
        visited[i][j] = false
        return -1
    }
    if (originalMatrix[i][j] != '.' && originalMatrix[prevI][prevJ] == '.') {
//        println("original:")
//        printMatrix(originalMatrix)
//        println("dfs into pipe " + " " + i + " " + j)
        val next = dfsIntoPipe(matrix, i, j, prevI, prevJ)
        if (isValidPos(matrix, next.second.first, next.second.second)) {
            visited[next.second.first][next.second.second] = true
        }
        val dfsResult = dfs(matrix, visited, next.first.first, next.first.second, next.second.first, next.second.second, k)
        if (dfsResult >= 0) {
            return dfsResult
        }
        visited[i][j] = false
        if (isValidPos(matrix, next.second.first, next.second.second)) {
            visited[next.second.first][next.second.second] = false
        }
        return -1
    }
    for ((first, second) in getPipeNeighbours(matrix, i, j)) {
        if (!visited[first][second]) {
            val dfsResult = dfs(matrix, visited, first, second, i, j,k)
            if (dfsResult >= 0) {
                return dfsResult
            }
        }
    }
    return -1
}

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = File("9.txt").readLines()
    val matrix = mutableListOf<MutableList<Char>>()
    val visited = mutableListOf<MutableList<Boolean>>()
    for (line in lines) {
        matrix += line.toMutableList()
        visited += MutableList(line.length) { false }
    }
    while (fillMatrix(matrix) > 0) {
//        println("filling matrix")
//        printMatrix(matrix)
//        println()
    }
    printMatrix(matrix)
//    println(isAllowedNeighbourPipe(matrix, 0, 1, 0, 0))
//    println(isAllowedNeighbourPipe(matrix, 0, 1, 0, 2))
//    println(matrixPrice(matrix))
    var k = 0
    for (row in matrix) {
        val rowCopy = mutableListOf<Char>()
        for (c in row) {
            rowCopy += c
            if (c == '.') {
                k ++
            }
        }
        originalMatrix += rowCopy
    }
    println(k)
    val n = matrix.size
    val m = matrix[0].size
    for (i in 0..<n) {
        for (j in 0..<m) {
            if (matrix[i][j] != '.' && matrix[i][j] != '#') {
                for (neighbour in getPipeNeighbours(matrix, i, j)) {
                    val ni = neighbour.first
                    val nj = neighbour.second
                    if (matrix[ni][nj] == '.') {
                        val mapKey = Pair(Pair(i, j), Pair(ni, nj))
                        pipeExitMap[mapKey] = dfsIntoPipe(matrix, i, j, ni, nj)
                    }
                }
            }
        }
    }
//    visited[2][0] = true
    println(dfs(matrix, visited, n - 1, 1, n - 2, 0, k))
    // 8048844179
}

// java -cp aoc-2026-kotlin.jar _9_2Kt