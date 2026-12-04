
import kotlin.math.abs

fun findComplexity(code: String): Int {
    outer@for (i in 1..code.length) {
        for (j in 0..<i) {
            val letters = code.slice(j..<code.length step i).toSet()
            if (letters.size == 1 || letters.size == 2 && '?' in letters) {
                continue
            } else {
                continue@outer
            }
        }
        return i
    }
    return code.length
}

fun main() {
    fun part1(): Int {
        val barcodes = readInput()
        var cnt = 0
        barcodes.forEach {
            cnt += findComplexity(it)
        }
        return cnt
    }

    fun part2(): Int {
        val barcode = readInput().joinToString("")
        return findComplexity(barcode)
    }

    println(part1())
    println(part2())
}