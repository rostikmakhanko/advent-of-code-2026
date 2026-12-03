import java.util.*

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = generateSequence(::readLine).joinToString("\n").split("\n")
    val n = lines.size
    val m = lines[0].length
    var ans = 0
    for (i in 0..<n) {
        for (j in 0..<m) {
            if (lines[i][j] != '#') {
                continue
            }
            for (size in 1..<minOf(n - i, m - j)) {
                if (
                    lines[i + size][j] == '#'
                    && lines[i][j + size] == '#'
                    && lines[i + size][j + size] == '#'
                ) {
                    ans += 1;
                }
            }
        }
    }
    println(ans)
    // 405
}