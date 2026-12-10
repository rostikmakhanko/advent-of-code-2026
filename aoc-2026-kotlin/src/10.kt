import java.util.*
import java.io.File

fun dijkstraWithLoops(matrix: MutableList<String>, start: Pair<Int, Int>): Map<Pair<Int, Int>, Int> {
    val n = matrix.size
    val m = matrix[0].length
    val distances = mutableMapOf<Pair<Int, Int>, Int>().withDefault { Int.MAX_VALUE }
    val priorityQueue = PriorityQueue<Pair<Pair<Int, Int>, Int>>(compareBy { it.second })
    val visited = mutableSetOf<Pair<Pair<Int, Int>, Int>>()

    priorityQueue.add(start to 0)
    distances[start] = 0

    while (priorityQueue.isNotEmpty()) {
        val (node, currentDist) = priorityQueue.poll()
        if (visited.add(node to currentDist)) {
            val i = node.first
            val j = node.second
            val neighbours = listOf(
                Pair(i - 1, j),
                Pair(i, j + 1),
                Pair(i + 1, j),
                Pair(i, j - 1),
            )
            for (adjacent in neighbours) {
                val nextI = adjacent.first
                val nextJ = adjacent.second
                if (nextI < 0 || nextI == n || nextJ < 0 || nextJ == m) {
                    continue
                }
                if (matrix[nextI][nextJ] == '#') {
                    continue
                }
                val weight = 1
                val totalDist = currentDist + weight
                if (totalDist < distances.getValue(adjacent)) {
                    distances[adjacent] = totalDist
                    priorityQueue.add(adjacent to totalDist)
                }
            }
        }
    }
    return distances
}

fun solve(matrix: MutableList<String>): Long {
    val n = matrix.size
    val m = matrix[0].length
    val robots = mutableListOf<Pair<Int, Int>>()
    val distancesFromRobots = mutableListOf<Map<Pair<Int, Int>, Int>>()
    val shelters = mutableListOf<Pair<Int, Int>>()
    for (i in 0..<n) {
        for (j in 0..<m) {
            if (matrix[i][j] == '@') {
                robots += Pair(i, j)
                distancesFromRobots += dijkstraWithLoops(matrix, Pair(i, j))
            } else if (matrix[i][j] == 'S') {
                shelters += Pair(i, j)
            }
        }
    }
    var isShelterFree = MutableList(shelters.size) { true }
    var ans = Long.MAX_VALUE

    fun findAnd(curRobotIndex: Int, curAns: Long): Long {
        if (curRobotIndex == robots.size) {
            ans = minOf(ans, curAns)
            return curAns
        }
        var minAns = Long.MAX_VALUE
        for (i in 0..<shelters.size) {
            if (isShelterFree[i] && distancesFromRobots[curRobotIndex][shelters[i]] != null) {
                isShelterFree[i] = false
                minAns = minOf(
                    minAns,
                    findAnd(curRobotIndex + 1, curAns + (distancesFromRobots[curRobotIndex][shelters[i]] ?: 0)),
                )
                isShelterFree[i] = true
            }
        }
        return minAns
    }

    findAnd(0, 0)
    return ans
}

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = File("10.txt").readLines()
    var matrix = mutableListOf<String>()
    var ans: Long = 1
    var k = 0
    for (line in lines) {
        if (line == "") {
            k ++
            ans *= solve(matrix)
            matrix = mutableListOf()
        } else {
            matrix += line
        }
    }
    println("k = " + k)
    println(ans)
    // 277872640 too low
}