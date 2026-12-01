import java.util.*

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = generateSequence(::readLine).joinToString("\n").split("\n")
    // print(lines)
    val counts = Array<Int>(1005) { 0 }
    var maxCount = 0
    for (line in lines)  {
        val curNum = line.toInt()
        counts[curNum] += 1
        maxCount = maxOf(maxCount, counts[curNum])
    }
    var pairs: Array<Pair<Int, Int>> = emptyArray()
    for (i in 0..1004) {
        if (counts[i] > 0) {
            pairs += Pair(counts[i], i)
        }
    }
    pairs.sortBy { it.first }
    val ans = pairs[0].second * pairs[1].second * pairs[2].second
    println(ans)
}