import java.util.*

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = generateSequence(::readLine).joinToString("\n").split("\n")
    val colors = "roygbv"
    val s = lines[0]
    var curPos = 0
    var distance = 0
    for (i in 0..<s.length) {
        val nextPos = colors.indexOf(s[i])
        if (nextPos > curPos) {
            distance += nextPos - curPos
        } else {
            distance += 5 - curPos + nextPos + 1
        }
        curPos = nextPos
    }
    println(distance)
    // 3400
}