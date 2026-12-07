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
//            from[nameFrom] = Pair(Pair(-x, -y), name)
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
        for ((nameFrom, value) in from) {
            val nameTo = value.second
            val xDiff = value.first.first
            val yDiff = value.first.second
            if (nameTo == name && at.containsKey(nameFrom)) {
                val ansX = (at[nameFrom]?.first ?: 0) - xDiff
                val ansY = (at[nameFrom]?.second ?: 0) - yDiff
                val ans = Pair(ansX, ansY)
                at[nameTo] = ans
                return ans
            }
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
        println("Couldn't find coordinates of " + name)
        return Pair(0, 0)
    }

    fun getCoordinatesViaBetween(name: String?): Pair<Int, Int> {
        if (between.containsKey(name)) {
            val name1 = between[name]?.first ?: ""
            val name2 = between[name]?.second ?: ""
            val ansX = (getCoordinates(name1)?.first?.plus(getCoordinates(name2)?.first ?: 0) ?: 0) / 2
            val ansY = (getCoordinates(name1)?.second?.plus(getCoordinates(name2)?.second ?: 0) ?: 0) / 2
            val ans = Pair(ansX, ansY)
            at[name ?: ""] = ans
            return ans
        }
        println("Couldn't find coordinates via between of " + name)
        return Pair(0, 0)
    }

    for (i in 0..100000) {
        var k = 0
        for (line in lines) {
            if (line.indexOf("from") >= 0) {
                val a = line.split(' ')
                val name = a[0]
                val nameFrom = a[4]
                val x = a[2].split(',')[0].toInt()
                val y = a[2].split(',')[1].toInt()
                if (at.containsKey(nameFrom) && !at.containsKey(name)) {
                    println("here " + name + " because knows " + nameFrom)
                    from[name] = Pair(Pair(x, y), nameFrom)
                    getCoordinates(name)
                    k ++
                } else if (at.containsKey(name) && !at.containsKey(nameFrom)) {
                    println("it helps")
                    val fromX = (at[name]?.first ?: 0) - x
                    val fromY = (at[name]?.second ?: 0) - y
                    println("set " + nameFrom + " to " + Pair(fromX, fromY))
                    at[nameFrom] = Pair(fromX, fromY)
                    k ++
                }
//                from[nameFrom] = Pair(Pair(-x, -y), name)
            } else if (line.indexOf("between") >= 0) {
                val a = line.split(' ')
                val name = a[0]
                val name1 = a[3]
                val name2 = a[5]
                if (at.containsKey(name1) && at.containsKey(name2) && !at.containsKey(name)) {
                    getCoordinatesViaBetween(name)
                    k ++
                } else if (at.containsKey(name) && at.containsKey(name1) && !at.containsKey(name2)) {
                    val x = at[name]?.first ?: 0
                    val y = at[name]?.second ?: 0
                    val x1 = at[name1]?.first ?: 0
                    val y1 = at[name1]?.second ?: 0
                    val diffX = x1 - x
                    val diffY = y1 - y
                    at[name2] = Pair(x - diffX, y - diffY)
                    k ++
                } else if (at.containsKey(name) && at.containsKey(name2) && !at.containsKey(name1)) {
                    val x = at[name]?.first ?: 0
                    val y = at[name]?.second ?: 0
                    val x2 = at[name2]?.first ?: 0
                    val y2 = at[name2]?.second ?: 0
                    val diffX = x2 - x
                    val diffY = y2 - y
                    at[name1] = Pair(x - diffX, y - diffY)
                    k ++
                }

            }
        }
//        for ((name, value) in from.entries.iterator()) {
//            if (at.containsKey(name)) {
//                continue
//            }
//            val nameFrom = value.second
//            if (at.containsKey(nameFrom)) {
//                println("Search for " + name)
//                k += 1
//                getCoordinates(name)
//            }
//        }
//        for ((name, value) in between.entries.iterator()) {
//            if (at.containsKey(name)) {
//                continue
//            }
//            val name1 = value.first
//            val name2 = value.second
//            if (at.containsKey(name1) && at.containsKey(name2)) {
//                k += 1
//                getCoordinatesViaBetween(name)
//            }
//        }
        if (k == 0) {
            println("Exit on iteration " + i)
            break
        }
    }

    println("--------")

    val ansPair = getCoordinates("X")
    val ans = "" + ansPair?.first + "," + ansPair?.second
    println(ans)
    // 69,-326 is incorrect
}