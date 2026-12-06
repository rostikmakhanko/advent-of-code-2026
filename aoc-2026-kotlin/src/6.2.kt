import java.util.*
import kotlin.math.sqrt
import kotlin.system.exitProcess

val MAX_NUM = 100005;

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = generateSequence(::readLine).joinToString("\n").split("\n")
    val adj: HashMap<Int, MutableList<Int>> = hashMapOf()
    for (line in lines) {
        val arr = line.split('-')
        val v1 = arr[0].toInt()
        val neighbours = arr[1].split(',')
        for (neighbour in neighbours) {
            val v2 = neighbour.toInt()
            if (!adj.containsKey(v1)) {
                adj[v1] = mutableListOf()
            }
            if (!adj.containsKey(v2)) {
                adj[v2] = mutableListOf()
            }
            adj.getValue(v1).add(v2)
            adj.getValue(v2).add(v1)
        }
    }
//    println(adj)
    val n = adj.size
    val squareEdgeLen = sqrt(n.toDouble()).toInt()
//    println("squareEdgeLen " + squareEdgeLen)
    val markCounts: MutableMap<Int, Int> = mutableMapOf<Int, Int>().withDefault { 0 }

    fun bfsWithMarkingOnDepth(v: Int, needDepth: Int) {
        val visited: HashMap<Int, Boolean> = HashMap<Int, Boolean>()
        val queue: Queue<Pair<Int, Int>> = LinkedList()
        queue.add(Pair(v, 0))
        while (!queue.isEmpty()) {
            val cur = queue.remove()
            val curV = cur.first
            val curDepth = cur.second
//            println("visit " + curV + " on depth " + curDepth)
            if (curDepth == needDepth) {
                markCounts[curV] = markCounts.getOrDefault(curV, 0) + 1
            } else if (curDepth > needDepth) {
                break
            }
            visited[curV] = true
            for (nextV in adj[curV].orEmpty()) {
                if (!visited.containsKey(nextV)) {
                    visited[nextV] = true
                    queue.add(Pair(nextV, curDepth + 1))
                }
            }
        }
    }

    for ((v, neighbours) in adj.entries.iterator()) {
        if (neighbours.size == 2) {
            bfsWithMarkingOnDepth(v, squareEdgeLen - 1)
        }
    }

//    println(markCounts)
    var ans = -1
    for ((v, markCount) in markCounts) {
        if (markCount == 4) {
            ans = v
            break
        }
    }
    println(ans)

    fun getCommonNotVisitedNeighbourValue(
        coordinates: MutableMap<Int, Pair<Int, Int>>,
        v1: Int,
        v2: Int,
    ): Int {
        for (nextV1 in adj[v1].orEmpty()) {
            for (nextV2 in adj[v2].orEmpty()) {
                if (nextV1 == nextV2 && !coordinates.containsKey(nextV1)) {
                    return nextV1
                }
            }
        }
//        println("getCommonNotVisitedNeighbourValue did not find any suitable value for v1 = " + v1 + " , v2 = " + v2)
        return -1
    }

    fun getNotVisitedNeighbourValue(
        coordinates: MutableMap<Int, Pair<Int, Int>>,
        v1: Int,
    ): Int {
        for (nextV1 in adj[v1].orEmpty()) {
            if (!coordinates.containsKey(nextV1)) {
                return nextV1
            }
        }
//        println("getNotVisitedNeighbourValue did not find any suitable neighbour for v1 = " + v1)
        return -1
    }

    fun printGrid(grid: MutableList<MutableList<Int>>) {
        val n = grid.size
        for (i in 0..<n) {
            println(grid[i])
        }
    }

    fun fillGridCell(
        grid: MutableList<MutableList<Int>>,
        coordinates: MutableMap<Int, Pair<Int, Int>>,
        i: Int,
        j: Int,
        value: Int,
    ) {
        if (value == -1) {
//            println("TRYING TO FILL GRID CELL WITH -1!!! at i = " + i + " , j = " + j)
            return
        }
//        println("FILL CELL at i = " + i + " , j = " + j + " with " + value)
        grid[i][j] = value
        coordinates[value] = Pair(i, j)
    }

//    fun restoreGrid(grid: MutableList<MutableList<Int>>, coordinates: MutableMap<Int, Pair<Int, Int>>) {
//        val n = grid.size
//        val centerI = n / 2
//        var curRadius = 1
//        var curI = n / 2 - 1
//        var curJ = n / 2
//        while (curI >= 0) {
//            // from top-center to top-right corner
//            curJ = n / 2 + 1
//            while (curJ <= centerI + curRadius) {
//                val curVal = getCommonNotVisitedNeighbourValue(coordinates, grid[curI][curJ - 1], grid[curI + 1][curJ])
//                fillGridCell(grid, coordinates, curI, curJ, curVal)
//                curJ += 1
//            }
//            curJ -= 1
//            curI += 1
//            // from top-right corner to bottom-right corner
//            while (curI <= centerI + curRadius) {
//                if (grid[curI][curJ] == 0) {
//                    val curVal = getCommonNotVisitedNeighbourValue(coordinates, grid[curI - 1][curJ], grid[curI][curJ - 1])
//                    fillGridCell(grid, coordinates, curI, curJ, curVal)
//                }
//                curI += 1
//            }
//            curI -= 1
//            curJ -= 1
//            // from bottom-right corner to bottom-left corner
//            while (curJ >= centerI - curRadius) {
//                if (grid[curI][curJ] == 0) {
//                    val curVal = getCommonNotVisitedNeighbourValue(coordinates, grid[curI - 1][curJ], grid[curI][curJ + 1])
//                    fillGridCell(grid, coordinates, curI, curJ, curVal)
//                }
//                curJ -= 1
//            }
//            curJ += 1
//            curI -= 1
//            // from bottom-left corner to top-left corner
//            while (curI >= centerI - curRadius) {
//                if (grid[curI][curJ] == 0) {
//                    val curVal = getCommonNotVisitedNeighbourValue(coordinates, grid[curI + 1][curJ], grid[curI][curJ + 1])
//                    fillGridCell(grid, coordinates, curI, curJ, curVal)
//                }
//                curI -= 1
//            }
//            curI += 1
//            curJ += 1
//            // from top-left corner to top-center
//            while (curJ < centerI) {
//                val curVal = getCommonNotVisitedNeighbourValue(coordinates, grid[curI][curJ - 1], grid[curI + 1][curJ])
//                fillGridCell(grid, coordinates, curI, curJ, curVal)
//                curJ += 1
//            }
//            curJ += 1
//
//            curI -= 1
//            if (curI < 0) {
//                break
//            }
//            // set next top-center
//            fillGridCell(
//                grid,
//                coordinates,
//                centerI - curRadius - 1,
//                centerI,
//                getNotVisitedNeighbourValue(coordinates, grid[centerI - curRadius][centerI]),
//            )
//            // set next right-center
//            fillGridCell(
//                grid,
//                coordinates,
//                centerI,
//                centerI + curRadius + 1,
//                getNotVisitedNeighbourValue(coordinates, grid[centerI][centerI + curRadius]),
//            )
//            // set next bottom-center
//            fillGridCell(
//                grid,
//                coordinates,
//                centerI + curRadius + 1,
//                centerI,
//                getNotVisitedNeighbourValue(coordinates, grid[centerI + curRadius][centerI]),
//            )
//            // set next left-center
//            fillGridCell(
//                grid,
//                coordinates,
//                centerI,
//                centerI - curRadius - 1,
//                getNotVisitedNeighbourValue(coordinates, grid[centerI][centerI - curRadius]),
//            )
//            curRadius += 1
//        }
//    }

    fun restoreRow(
        grid: MutableList<MutableList<Int>>,
        coordinates: MutableMap<Int, Pair<Int, Int>>,
        i: Int,
        jFrom: Int,
        jToExclusive: Int,
        iDiffToKnown: Int,
    ) {
        val jStep = if (jFrom < jToExclusive) 1 else -1
        var curJ = jFrom
        while (curJ != jToExclusive) {
//            println("curJ = " + curJ + " jStep = " + jStep)
//            println("i = " + i)
            val curVal = getCommonNotVisitedNeighbourValue(coordinates, grid[i][curJ - jStep], grid[i + iDiffToKnown][curJ])
            fillGridCell(grid, coordinates, i, curJ, curVal)
            curJ += jStep
        }
    }

    fun restoreColumn(
        grid: MutableList<MutableList<Int>>,
        coordinates: MutableMap<Int, Pair<Int, Int>>,
        j: Int,
        iFrom: Int,
        iToExclusive: Int,
        jDiffToKnown: Int,
    ) {
        val iStep = if (iFrom < iToExclusive) 1 else -1
        var curI = iFrom
        while (curI != iToExclusive) {
            val curVal = getCommonNotVisitedNeighbourValue(coordinates, grid[curI - iStep][j], grid[curI][j + jDiffToKnown])
            fillGridCell(grid, coordinates, curI, j, curVal)
            curI += iStep
        }
    }

    fun restoreCorner(
        grid: MutableList<MutableList<Int>>,
        coordinates: MutableMap<Int, Pair<Int, Int>>,
        i: Int,
        j: Int,
        diffI: Int,
        diffJ: Int,
    ) {
        val curVal = getCommonNotVisitedNeighbourValue(coordinates, grid[i + diffI][j], grid[i][j + diffJ])
        fillGridCell(grid, coordinates, i, j, curVal)
    }

    fun restoreGrid2(grid: MutableList<MutableList<Int>>, coordinates: MutableMap<Int, Pair<Int, Int>>) {
        val n = grid.size
        val centerI = n / 2
        var curRadius = 1
        var curI = centerI - curRadius
        var curJ = n / 2
        while (centerI - curRadius >= 0) {
            var fromJ = 0
            var toJ = 0
            // from top-center to top-right corner
            val topI = centerI - curRadius
            fromJ = centerI + 1
            toJ = centerI + curRadius
            restoreRow(grid, coordinates, topI, fromJ, toJ, 1)
            restoreColumn(grid, coordinates, topI, fromJ, toJ, 1)

            // from top-center to top-left corner
            fromJ = centerI - 1
            toJ = centerI - curRadius
            restoreRow(grid, coordinates, topI, fromJ, toJ, 1)
            restoreColumn(grid, coordinates, topI, fromJ, toJ, 1)

            // from bottom-center to bottom-right
            val bottomI = centerI + curRadius
            fromJ = centerI + 1
            toJ = centerI + curRadius
            restoreRow(grid, coordinates, bottomI, fromJ, toJ, -1)
            restoreColumn(grid, coordinates, bottomI, fromJ, toJ, -1)

            // from bottom-center to bottom-left
            fromJ = centerI - 1
            toJ = centerI - curRadius
            restoreRow(grid, coordinates, bottomI, fromJ, toJ, -1)
            restoreColumn(grid, coordinates, bottomI, fromJ, toJ, -1)

            // top-right corner
            restoreCorner(grid, coordinates, topI, bottomI, 1, -1)
            // bottom-right corner
            restoreCorner(grid, coordinates, bottomI, bottomI, -1, -1)
            // bottom-left corner
            restoreCorner(grid, coordinates, bottomI, topI, -1, 1)
            // top-left corner
            restoreCorner(grid, coordinates, topI, topI, 1, 1)

            println("grid after filling radius " + curRadius)
            printGrid(grid)

            if (centerI - curRadius <= 0) {
                break
            }
            // set next top-center
            fillGridCell(
                grid,
                coordinates,
                centerI - curRadius - 1,
                centerI,
                getNotVisitedNeighbourValue(coordinates, grid[centerI - curRadius][centerI]),
            )
            // set next right-center
            fillGridCell(
                grid,
                coordinates,
                centerI,
                centerI + curRadius + 1,
                getNotVisitedNeighbourValue(coordinates, grid[centerI][centerI + curRadius]),
            )
            // set next bottom-center
            fillGridCell(
                grid,
                coordinates,
                centerI + curRadius + 1,
                centerI,
                getNotVisitedNeighbourValue(coordinates, grid[centerI + curRadius][centerI]),
            )
            // set next left-center
            fillGridCell(
                grid,
                coordinates,
                centerI,
                centerI - curRadius - 1,
                getNotVisitedNeighbourValue(coordinates, grid[centerI][centerI - curRadius]),
            )
            curRadius += 1
        }
    }

    fun isFilledGridValid(grid: MutableList<MutableList<Int>>): Boolean {
        val n = grid.size
        for (i in 0..<n) {
            for (j in 0..<n) {
                if (grid[i][j] == -1) {
                    return false
                }
            }
        }
        return true
    }

    fun getTwoPointsDiff(x1: Int, y1: Int, x2: Int, y2: Int): Pair<Int, Int> {
        return Pair(x2 - x1, y2 - y1)
    }

    fun getTwoPointsDiff(p1: Pair<Int, Int>?, p2: Pair<Int, Int>?): Pair<Int, Int> {
        if (p1 == null || p2 == null) {
            return Pair(MAX_NUM, MAX_NUM)
        }
        return getTwoPointsDiff(p1.first, p1.second, p2.first, p2.second)
    }

    fun checkCoordinates(
        coordinates: MutableMap<Int, Pair<Int, Int>>,
        id1: Int,
        x1: Int,
        y1: Int,
        id2: Int,
        x2: Int,
        y2: Int,
        id3: Int,
        x3: Int,
        y3: Int,
    ): Boolean {
        return (
                getTwoPointsDiff(x1, y1, x2, y2) == getTwoPointsDiff(coordinates[id1], coordinates[id2])
                && getTwoPointsDiff(x1, y1, x3, y3) == getTwoPointsDiff(coordinates[id1], coordinates[id3])
                && getTwoPointsDiff(x2, y2, x3, y3) == getTwoPointsDiff(coordinates[id2], coordinates[id3])
        )
    }

    for (i1 in 0..<4) {
        for (i2 in 0..<4) {
            if (i2 == i1) {
                continue
            }
            for (i3 in 0..<4) {
                if (i3 == i2 || i3 == i1) {
                    continue
                }
                for (i4 in 0..<4) {
                    if (i4 == i3 || i4 == i2 || i4 == i1) {
                        continue
                    }
                    val grid: MutableList<MutableList<Int>> = MutableList(squareEdgeLen) { i -> MutableList(squareEdgeLen) { j -> 0 } }
                    val coordinates: MutableMap<Int, Pair<Int, Int>> = mutableMapOf<Int, Pair<Int, Int>>().withDefault { Pair(MAX_NUM, MAX_NUM) }
                    val centerIndex = squareEdgeLen / 2
                    grid[centerIndex][centerIndex] = ans
                    fillGridCell(grid, coordinates, centerIndex, centerIndex, ans)
                    fillGridCell(grid, coordinates, centerIndex - 1, centerIndex, adj[ans]?.get(i1) ?: -1)
                    fillGridCell(grid, coordinates, centerIndex, centerIndex + 1, adj[ans]?.get(i2) ?: -1)
                    fillGridCell(grid, coordinates, centerIndex + 1, centerIndex, adj[ans]?.get(i3) ?: -1)
                    fillGridCell(grid, coordinates, centerIndex, centerIndex - 1, adj[ans]?.get(i4) ?: -1)
                    printGrid(grid)
                    restoreGrid2(grid, coordinates)
                    if (isFilledGridValid(grid)) {
                        println("Valid filled grid")
                        printGrid(grid)
                        println(coordinates)
//                         Example:
//                        val id1 = 1
//                        val x1 = 11
//                        val y1 = 20
//                        val id2 = 2
//                        val x2 = 10
//                        val y2 = 22
//                        val id3 = 3
//                        val x3 = 12
//                        val y3 = 20
//                        val idSearch = 7

//                        My 4-size square test:
//                        val id1 = 1
//                        val x1 = 1
//                        val y1 = 1
//                        val id2 = 2
//                        val x2 = 1
//                        val y2 = 2
//                        val id3 = 3
//                        val x3 = 1
//                        val y3 = 3
//                        val idSearch = 16

//                        My puzzle input:
                        val id1 = 1
                        val x1 = 47
                        val y1 = 30
                        val id2 = 2
                        val x2 = 29
                        val y2 = 59
                        val id3 = 3
                        val x3 = 56
                        val y3 = 35
                        val idSearch = 2026
                        if (checkCoordinates(coordinates, id1, x1, y1, id2, x2, y2, id3, x3, y3)) {
                            println("Found valid filled grid with valid coordinates")
                            val diffX = getTwoPointsDiff(coordinates[id1], Pair(x1, y1)).first
                            val diffY = getTwoPointsDiff(coordinates[id1], Pair(x1, y1)).second
                            val xSearch = coordinates[idSearch]?.first?.plus(diffX)
                            val ySearch = coordinates[idSearch]?.second?.plus(diffY)
                            println("" + xSearch + "," + ySearch)
                            return
                        }
                    }

                }
            }
        }
    }
    // 27,45
}

//adj[1][1378, 1117, 205, 729]
//adj[2][914, 1296, 989, 784]
//adj[3][1235, 568, 1523, 407]

//1 2 3 4
//5 6 7 8
//9 10 11 12
//13 14 15 16

//1-2,5
//2-6,3
//3-4,7
//4-8
//5-6,9
//6-7,10
//7-8,11
//8-12
//9-10,13
//10-11,14
//11-12,15
//12-16
//13-14
//14-15
//15-16
