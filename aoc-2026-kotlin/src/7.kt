import java.util.*

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = generateSequence(::readLine).joinToString("\n").split("\n")
    val at = mutableMapOf<String, Pair<Int, Int>>().withDefault { Pair(0, 0) }
    val from = mutableMapOf<String, Pair<Pair<Int, Int>, String>>().withDefault { Pair(Pair(0, 0), "") }
    val between = mutableMapOf<String, Pair<String, String>>()
    for (line in lines) {
        if (line.indexOf("at") >= 0) {
            val a = line.split(' ')
            val name = a[0]
            val x = a[3].split(',')[0].toInt()
            val y = a[3].split(',')[1].toInt()
            at[name] = Pair(x, y)
        } else if (line.indexOf("from") >= 0) {
            val a = line.split(' ')
            val name = a[0]
            val nameFrom = a[4]
            val x = a[2].split(',')[0].toInt()
            val y = a[2].split(',')[1].toInt()
            from[name] = Pair(Pair(x, y), nameFrom)
        } else if (line.indexOf("between") >= 0) {
            val a = line.split(' ')
            val name = a[0]
            val name1 = a[3]
            val name2 = a[5]
            between[name] = Pair(name1, name2)
        }
    }

    fun getCoordinates(name: String?): Pair<Int, Int>? {
        if (at.containsKey(name)) {
            return at[name]
        }
        if (from.containsKey(name)) {
            val fromVal = from[name]
            val xDiff = fromVal?.first?.first ?: 0
            val yDiff = fromVal?.first?.second ?: 0
            val nameFrom = fromVal?.second
            val ansX = getCoordinates(nameFrom)?.first?.plus(xDiff)
            val ansY = getCoordinates(nameFrom)?.second?.plus(yDiff)
            val ans = Pair(ansX ?: 0, ansY ?: 0)
            at[name ?: ""] = ans
            return ans
        }
        if (between.containsKey(name)) {
            val name1 = between[name]?.first ?: ""
            val name2 = between[name]?.second ?: ""
            val ansX = (getCoordinates(name1)?.first?.plus(getCoordinates(name2)?.first ?: 0) ?: 0) / 2
            val ansY = (getCoordinates(name1)?.second?.plus(getCoordinates(name2)?.second ?: 0) ?: 0) / 2
            val ans = Pair(ansX, ansY)
            at[name ?: ""] = ans
            return ans
        }
        return Pair(0, 0)
    }

    val ansPair = getCoordinates("SHOVEL")
    val ans = "" + ansPair?.first + "," + ansPair?.second
    println(ans)
    // 14381,17240
}