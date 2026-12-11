import java.util.*
import java.io.File
import kotlin.collections.plusAssign

//fun applyInstruction(sign: String, a: String, b: String, acc: Long): Long {
//    if (a == "acc") {
//        if (sign == "+") {
//            return acc + b.toLong()
//        } else {
//            return acc - b.toLong()
//        }
//    } else {
//        if (sign == "+") {
//            return a.toLong() + acc
//        } else {
//            return a.toLong() - acc
//        }
//    }
//}

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = File("11.txt").readLines()
    var minAcc: Long = -523271296000000
    var maxAcc: Long = -52327129
    var ans = 0
    for (i in minAcc..maxAcc) {
        var acc = i
        for (line in lines) {
            val a = line.split(' ')
            val instructionSign = a[3]
            val instructionA = a[2]
            val instructionB = a[4]
            if (line.indexOf("if") >= 0) {
                val conditionSign = a[7]
                val conditionNum = a[8].toLong()
                if (conditionSign == "<") {
                    if (acc < conditionNum) {
                        acc = applyInstruction(instructionSign, instructionA, instructionB, acc)
                    }
                } else if (conditionSign == ">") {
                    if (acc > conditionNum) {
                        acc = applyInstruction(instructionSign, instructionA, instructionB, acc)
                    }
                }
            } else {
                acc = applyInstruction(instructionSign, instructionA, instructionB, acc)
            }
        }
        if (acc == 2026.toLong()) {
            ans ++
        }
        println(ans)
    }
    println(ans)
    // 74046096
}