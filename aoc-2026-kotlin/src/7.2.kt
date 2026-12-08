import java.util.*

fun main(args: Array<String>) {
    val sc = Scanner(System.`in`)
    val lines = generateSequence(::readLine).joinToString("\n").split("\n")
    val counts = mutableMapOf<String, Int>().withDefault { 0 }
    val at = mutableMapOf<String, Pair<Int, Int>>().withDefault { Pair(0, 0) }
    val from = mutableMapOf<String, Pair<Pair<Int, Int>, String>>().withDefault { Pair(Pair(0, 0), "") }
    val between = mutableMapOf<String, Pair<String, String>>()
    for (line in lines) {
        val names = mutableListOf<String>()
        if (line.indexOf("at") >= 0) {
            val a = line.split(' ')
            val name = a[0]
            names += name
            val x = a[3].split(',')[0].toInt()
            val y = a[3].split(',')[1].toInt()
            at[name] = Pair(x, y)
        } else if (line.indexOf("from") >= 0) {
            val a = line.split(' ')
            val name = a[0]
            val nameFrom = a[4]
            names += name
            names += nameFrom
            val x = a[2].split(',')[0].toInt()
            val y = a[2].split(',')[1].toInt()
            from[name] = Pair(Pair(x, y), nameFrom)
//            from[nameFrom] = Pair(Pair(-x, -y), name)
        } else if (line.indexOf("between") >= 0) {
            val a = line.split(' ')
            val name = a[0]
            val name1 = a[3]
            val name2 = a[5]
            names += name
            names += name1
            names += name2
            between[name] = Pair(name1, name2)
        }
        for (name in names) {
            if (!counts.containsKey(name)) {
                counts[name] = 1
            } else {
                counts[name] = counts[name]?.plus(1) ?: 0
            }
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

    fun getMid(name1: String, name2: String): Pair<Int, Int> {
        val x1 = at[name1]?.first ?: 0
        val y1 = at[name1]?.second ?: 0
        val x2 = at[name2]?.first ?: 0
        val y2 = at[name2]?.second ?: 0
        return Pair((x1 + x2) / 2, (y1 + y2) / 2)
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
//                    println("here " + name + " because knows " + nameFrom)
//                    from[name] = Pair(Pair(x, y), nameFrom)
//                    getCoordinates(name)
                    at[name] = Pair((at[nameFrom]?.first ?: 0) + x, (at[nameFrom]?.second ?: 0) + y)
                    k ++
                } else if (at.containsKey(name) && !at.containsKey(nameFrom)) {
//                    println("it helps")
                    val fromX = (at[name]?.first ?: 0) - x
                    val fromY = (at[name]?.second ?: 0) - y
//                    println("set " + nameFrom + " to " + Pair(fromX, fromY))
                    at[nameFrom] = Pair(fromX, fromY)
                    k ++
                } else {
//                    println("at[name]: " + at[name] + " at[nameFrom]: " + at[nameFrom])
                }
//                from[nameFrom] = Pair(Pair(-x, -y), name)
            } else if (line.indexOf("between") >= 0) {
                val a = line.split(' ')
                val name = a[0]
                val name1 = a[3]
                val name2 = a[5]
                if (at.containsKey(name1) && at.containsKey(name2) && !at.containsKey(name)) {
                    val x1 = at[name1]?.first ?: 0
                    val y1 = at[name1]?.second ?: 0
                    val x2 = at[name2]?.first ?: 0
                    val y2 = at[name2]?.second ?: 0
                    at[name] = Pair((x1 + x2) / 2, (y1 + y2) / 2)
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
                } else if (!at.containsKey(name)) {
                    for (lineb in lines) {
                        if (line != lineb && lineb.indexOf("between") >= 0) {
                            val b = lineb.split(' ')
                            val nameb = b[0]
                            if (!at.containsKey(nameb)) {
                                continue
                            }
                            val name1b = b[3]
                            val name2b = b[5]
                            if (
                                (name1b == name1 && name2b == name2)
                                || (name1b == name2 && name2b == name1)
                            ) {
                                println("same between lines " + line + " " + lineb)
                                println("set " + name + " to " + at[nameb]!!)
                                at[name] = at[nameb]!!
                                k++
                            }
                        }
                    }
                }
                for (lineb in lines) {
                    if (line != lineb && lineb.indexOf("between") >= 0) {
                        val b = lineb.split(' ')
                        val nameb = b[0]
                        val name1b = b[3]
                        val name2b = b[5]
                        if (nameb == "VRRM") {
                            println("!!!!!!!!!!!!!!!!VRRM")
                        }
                        var same1: String? = null
                        var same2: String? = null
                        // name1, name2
                        // name1b, name2b
                        if (nameb == name) {
                            if (name1 == name1b) {
                                same1 = name2
                                same2 = name2b
                            } else if (name1 == name2b) {
                                same1 = name2
                                same2 = name1b
                            } else if (name2 == name1b) {
                                same1 = name1
                                same2 = name2b
                            } else if (name2 == name2b) {
                                same1 = name1
                                same2 = name1b
                            }
                        } else if (
                            (name1 == name1b && name2 == name2b) or (name1 == name2b && name2 == name1b)
                        ) {
                            if (at.containsKey(name) && !at.containsKey(nameb)) {
                                same1 = name
                                same2 = nameb
                            } else if (at.containsKey(nameb) && !at.containsKey(name)) {
                                same1 = name
                                same2 = nameb
                            }
                        }
//                            println("same1 " + same1 + " same2 " + same2)
                        if (same1 != null && same2 != null) {
                            if (at.containsKey(same1) && !at.containsKey(same2)) {
                                at[same2] = at[same1]!!
                                k ++
                            } else if (at.containsKey(same2) && !at.containsKey(same1)) {
                                at[same1] = at[same2]!!
                                k ++
                            }
                        }
                    }
                }
            }
        }
        println("k is " + k + " after iteration " + i)
        if (k == 0) {
            println("Exit on iteration " + i)
            break
        }
    }

    println("--------")

    println("found coordinates of " + at.size + " names, while there are " + counts.size)
    val ans = "" + at["X"]?.first + "," + at["X"]?.second
    println(ans)
    println(getCoordinates("X"))
    // 69,-326 is incorrect
}