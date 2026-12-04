import java.util.*

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val line = generateSequence(::readLine).joinToString("")
    val lines = listOf(line)
//    println(lines[0])
    val n = lines.size
    var ans = 0
    for (i in 0..<n) {
        val m = lines[i].length
        var curAns = 0
        for (k in 1..m) {
            val s = mutableListOf<Char>()
            for (j in 0..<k) {
                s += lines[i][j]
            }
            var possible = true
            for (j in 0..<m) {
                if (lines[i][j] == '?') {
                    continue
                }
                if (s[j % k] == '?') {
                    s[j % k] = lines[i][j]
                    continue
                }
                if (s[j % k] != lines[i][j]) {
                    possible = false
                    break
                }
            }
            if (possible) {
                curAns += k
                break
            }
        }
        ans += curAns
//        println(curAns)
    }
    println(ans)
    // 8132
}