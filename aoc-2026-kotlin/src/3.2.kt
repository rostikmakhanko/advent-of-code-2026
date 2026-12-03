import java.util.*

fun isValidPoint(i: Int, j: Int, n: Int, m: Int): Boolean {
    return i in 0..<n && j in 0..<m
}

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
    for (i1 in 0..<n) {
        for (j1 in 0..<m) {
            if (lines[i1][j1] == '.') {
                continue
            }
            for (i2 in i1 + 1..<n) {
                for (j2 in j1 + 1 ..<m) {
                    if (i1 == i2 && j1 == j2) {
                        continue
                    }
                    if (lines[i2][j2] == '.') {
                        continue
                    }
                    val diffI = i2 - i1
                    val diffJ = j2 - j1
                    val i3 = i2 + diffJ
                    val j3 = j2 - diffI
                    val i4 = i1 + diffJ
                    val j4 = j1 - diffI
//                    println(listOf(i1, j1))
//                    println(listOf(i2, j2))
//                    println(listOf(i3, j3))
//                    println(listOf(i4, j4))
                    if (isValidPoint(i3, j3, n, m) && isValidPoint(i4, j4, n, m)) {
                        if (lines[i3][j3] == '#' && lines[i4][j4] == '#') {
//                            println("good:")
//                            println(listOf(i1, j1))
//                            println(listOf(i2, j2))
//                            println(listOf(i3, j3))
//                            println(listOf(i4, j4))
                            ans += 1
                        }
                    }
                }
            }
        }
    }
    println(ans)
    // 2433
}