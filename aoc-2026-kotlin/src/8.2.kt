import java.util.*

// n * (n + 1) = 100000000000000
const val MAX_NEED_LEN: Int = 30000000

fun main(args: Array<String>) {
    val lines = generateSequence(::readLine).joinToString("\n").split("\n")
    val seed = lines[0].split(' ')[1]
    val passwordStart: Long = 100000000000000 + lines[1].split(' ')[2].toLong() - 1
    val passwordLength: Long = lines[2].split(' ')[2].toLong()
    var curS = seed
    var curI: Int = 0
    var curLen: Int = 1
    var curSLen: Long = curS.length.toLong()
    while (curSLen < passwordStart + passwordLength) {
//        println("" + curI + " " + curLen + " " + curSLen)
        if (curS.length < MAX_NEED_LEN) {
            var addS = ""
            for (i in curI + curLen - 1 downTo curI) {
                addS += curS[i.toInt()]
            }
            curS += addS
            curSLen += curLen
        } else {
            if (curSLen + curLen - 1 < passwordStart) {
                curSLen += curLen
            } else {
                var ansS = ""
                var ansI = curSLen + 1
                val addS = curS.substring(curI, curI + curLen - 1).reversed()
                var i = 0
                while (ansI < passwordStart + passwordLength) {
                    if (ansI >= passwordStart) {
                        ansS += addS[i]
                    }
                    ansI ++
                    i ++
                }
                println("start curSLen " + curSLen)
                curSLen += curLen
                println("curSLen " + curSLen)
                println("curLen " + curLen)
                println("ansS " + ansS)
                break
            }
        }
//        println("" + addS + " " + curS)
        curI ++
        curLen ++
    }
//    println(curS.substring(passwordStart, passwordStart + passwordLength))
    // 8132
}