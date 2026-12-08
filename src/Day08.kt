fun computeCharAtIndex(n: Long, word: String): Char {
    if (n < word.length) return word[n.toInt()]

    var l: Long = 0
    var r: Long = 100000000
    while (r - l > 1) {
        val mid: Long = (r + l) / 2
        if (word.length + (mid * (mid + 1)) / 2 > n) {
            r = mid
        } else {
            l = mid
        }
    }

    // correct offset in r
    val totalWordLengthAfterAppend = word.length + (r * (r + 1)) / 2
    val distanceToAppendedPartEnd = totalWordLengthAfterAppend - n - 1
    return computeCharAtIndex(r - 1 + distanceToAppendedPartEnd, word)
}

fun main() {
    fun part1(): String {
        var password = "fbgqtsvj"
        val start = 1387
        val length = 16

        var n = 1
        var ptr = 0
        while (password.length < start + length + 1) {
            password += password.slice(ptr..<ptr+n).reversed()
            ptr++
            n++
        }

        return password.slice(start-1..<start-1+length)
    }

    fun part2(): String {
        val password = "fbgqtsvj"
        val answerStart: Long = 1387 + 100000000000000
        val answerLength: Long = 16

        var result = ""
        for (i: Long in 0..<answerLength) {
            result += computeCharAtIndex(answerStart + i - 1, password)
        }

        return result
    }

    println(part1())
    println(part2())
}