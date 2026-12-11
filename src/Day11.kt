// Represents [l, r]
class NumberSegment(var l: Long, var r: Long) {
    fun executeCommand(command: List<String>): Set<NumberSegment> {
        if (command.size == 3) {
            // unconditional
            when (command[1]) {
                "+" -> {
                    val num = command[2].toLong()
                    return setOf(NumberSegment(l - num, r - num))
                }
                "-" -> {
                    val num = command[0].toLong()
                    return setOf(NumberSegment(num - r, num - l))
                }
            }
        } else {
            val condNum = command[6].toLong()
            when (command[1]) {
                "+" -> {
                    val x = command[2].toLong()
                    if (command[5] == "<") {
                        return listOf(
                            NumberSegment(Math.max(condNum, l), r),
                            NumberSegment(l - x, Math.min(r - x, condNum - 1))
                        ).filter {it.l <= it.r}.toSet()
                    } else {
                        return listOf(
                            NumberSegment(Math.max(l - x, condNum + 1), r - x),
                            NumberSegment(l, Math.min(condNum, r))
                        ).filter {it.l <= it.r}.toSet()
                    }
                }
                "-" -> {
                    val x = command[0].toLong()
                    if (command[5] == "<") {
                        return listOf(
                            NumberSegment(Math.max(condNum, l), r),
                            NumberSegment(Math.min(x - r, condNum - 1), x - l)
                        ).filter {it.l <= it.r}.toSet()
                    } else {
                        return listOf(
                            NumberSegment(Math.max(x - r, condNum + 1), x - l),
                            NumberSegment(l, Math.min(condNum, r))
                        ).filter {it.l <= it.r}.toSet()
                    }
                }
            }
        }
        return setOf()
    }
}

fun main() {
    fun part1(): Long {
        val commands = readInput().map {it.split(" ")}
            .map {it.slice(2..<it.size)}
        var acc: Long = 2026
        for (command in commands) {
            val execute = command.size == 3 ||
                    when (command[5]) {
                        ">" -> acc > command[6].toLong()
                        "<" -> acc < command[6].toLong()
                        else -> true
                    }
            if (execute) {
                when (command[1]) {
                    "+" -> {acc += command[2].toLong()}
                    "-" -> {acc = command[0].toLong() - acc}
                    else -> {}
                }
            }
        }
        return acc
    }

    fun part2(): Long {
        val commands = readInput().map {it.split(" ")}
            .map {it.slice(2..<it.size)}
            .reversed()
        var candidates: List<NumberSegment> = listOf(NumberSegment(2026, 2026))
        for (command in commands) {
            val newCandidates: MutableSet<NumberSegment> = HashSet()
            for (candidate in candidates) {
                newCandidates.addAll(candidate.executeCommand(command))
            }
            candidates = newCandidates.toList().sortedBy {it.l}.fold(listOf()) {
                acc, segment -> if (acc.isEmpty() || acc.last().r + 1 < segment.l) acc + segment else {acc.last().r = segment.r; acc}
            }
        }
        return candidates.sumOf { it.r - it.l + 1L }
    }

    println(part1())
    println(part2())
}