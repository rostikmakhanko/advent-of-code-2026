import java.util.*

fun main(args: Array<String>) {
    val lines = generateSequence(::readLine).joinToString("\n").split("\n")
    val seed = lines[0].split(' ')[1]
    val passwordStart = lines[1].split(' ')[2].toInt() - 1
    val passwordLength = lines[2].split(' ')[2].toInt()
    var curS = seed
    var curI = 0
    var curLen = 1
    while (curS.length < passwordStart + passwordLength) {
        var addS = ""
        for (i in curI + curLen - 1 downTo curI) {
            addS += curS[i]
        }
        curS += addS
//        println("" + addS + " " + curS)
        curI ++
        curLen ++
    }
    println(curS.substring(passwordStart, passwordStart + passwordLength))
    // jgbgqwfjgqnkfwbg
}