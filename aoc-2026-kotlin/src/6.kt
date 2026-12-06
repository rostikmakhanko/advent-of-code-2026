import java.util.*
import kotlin.math.sqrt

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
    // 603
}