import java.util.*

//fun toOct(num: Int): Int {
//    var curNum = num
//    var octNum = 0
//    var i = 1
//    while (curNum > 0) {
//        val rem = curNum % 8
//        octNum += rem * i
//        i *= 10
//        curNum /= 8
//    }
//    return octNum
//}
//
//fun pressButton(curVal: Int, button: String): Int {
//    val btn = button.substring(1, button.length - 1)
////    println("press " + button + " " + btn)
////    println(btn)
//    if (btn == "oct") {
//        return toOct(curVal)
//    } else if (btn == "bksp") {
//        return curVal / 10
//    } else if (btn[0] == '*') {
//        return curVal * btn.substring(1, btn.length).toInt()
//    } else if (btn[0] == '/') {
//        return curVal / btn.substring(1, btn.length).toInt()
//    } else if (btn.indexOf(">", 0, false) >= 0) {
//        return curVal.toString().replace(btn[0], btn[3]).toInt()
//    } else {
//        return curVal * 10 + btn.toInt()
//    }
//}

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = generateSequence(::readLine).joinToString("\n").split("\n")
    val s = lines[0]
    val buttons = s.split(' ')
    val results = mutableSetOf<Int>()

    fun generateResults(curVal: Int) {
        if (curVal.toString().length > 4) {
            return
        }
        if (curVal in results) {
            return
        }
        results.add(curVal)
        for (button in buttons) {
            generateResults(pressButton(curVal, button))
        }
    }

    generateResults(0)

    var ans = 0
    for (x in results) {
        ans += x
    }
    println(ans)
    // 38184659
}