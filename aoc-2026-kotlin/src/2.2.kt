import java.util.*

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = generateSequence(::readLine).joinToString("\n").split("\n")
    val colors = "roygbv"
    val counts = Array<Int>(6) { 0 }
    val bestOrder = "rvobyg"
    val s = lines[0]
    for (c in s) {
        counts[colors.indexOf(c)] += 1
    }
    var curPos = 0
    var distance = 0
    while (counts.sum() > 0) {
        var maxDistance = 0
        var nextI = 0
        for (i in 0..<6) {
            if (counts[i] > 0) {
                val c = colors[i]
                val nextPos = colors.indexOf(c)
                var curDistance = 0
                if (nextPos > curPos) {
                    curDistance += nextPos - curPos
                } else {
                    curDistance += 5 - curPos + nextPos + 1
                }
                if (curDistance > maxDistance) {
                    nextI = i
                    maxDistance = curDistance
                }
            }
        }
        distance += maxDistance
        counts[nextI] -= 1
        curPos = nextI
    }
    println(distance)
    // 5599
}