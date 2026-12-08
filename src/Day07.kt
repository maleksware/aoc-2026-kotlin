import com.microsoft.z3.*

var input: List<String> = listOf()

val knownCoordinates: MutableMap<String, Pair<Int, Int>?> = mutableMapOf()

operator fun Pair<Int, Int>.plus(other: Pair<Int, Int>) = Pair(this.first + other.first, this.second + other.second)
operator fun Pair<Int, Int>.minus(other: Pair<Int, Int>) = Pair(this.first - other.first, this.second - other.second)

fun parseCoord(description: String): Pair<Int, Int> {
    val stringCoord = description.split(",")
    return Pair(stringCoord[0].toInt(), stringCoord[1].toInt())
}

fun Context.addItemVariables(item: String, constants: MutableMap<String, Expr<RealSort>>) {
    if (constants.containsKey("x_$item")) return
    val itemX = this.mkConst("x_$item", this.mkRealSort())
    val itemY = this.mkConst("y_$item", this.mkRealSort())
    constants["x_$item"] = itemX
    constants["y_$item"] = itemY
}

fun updateData(): Boolean {
    var updated = false
    for (instruction in input) {
        val item = instruction.split(" is ")[0]
        val direction = instruction.split(" is ")[1].split(" ")
        if (knownCoordinates[item] == null) {
            // Extract information for this item
            when (direction[0]) {
                "between" -> {
                    val coordLeft = knownCoordinates[direction[1]]
                    val coordRight = knownCoordinates[direction[3]]
                    if (coordLeft != null && coordRight != null) {
                        knownCoordinates[item] = Pair((coordLeft.first + coordRight.first) / 2, (coordLeft.second + coordRight.second) / 2)
                        updated = true
                    }
                }

                "at" -> {
                    knownCoordinates[item] = parseCoord(direction[1])
                    updated = true
                }

                else -> {
                    if (knownCoordinates[direction[2]] != null) {
                        val delta = parseCoord(direction[0])
                        val itemCoord = knownCoordinates[direction[2]]!!
                        knownCoordinates[item] = itemCoord + delta
                        updated = true
                    }
                }
            }
        } else {
            // Try relaxing other items
            val currentItemCoord = knownCoordinates[item]!!
            when (direction[0]) {
                "between" -> {
                    val coordLeft = knownCoordinates[direction[1]]
                    val coordRight = knownCoordinates[direction[3]]
                    if (coordLeft != null && coordRight == null) {
                        // Relax right
                        val delta = currentItemCoord - coordLeft
                        knownCoordinates[direction[3]] = currentItemCoord + delta
                        updated = true
                    } else if (coordLeft == null && coordRight != null) {
                        // Relax left
                        val delta = currentItemCoord - coordRight
                        knownCoordinates[direction[1]] = currentItemCoord + delta
                        updated = true
                    }
                }

                "at" -> {
                    // Nothing to relax
                }

                else -> {
                    if (knownCoordinates[direction[2]] == null) {
                        val delta = parseCoord(direction[0])
                        knownCoordinates[direction[2]] = Pair(currentItemCoord.first - delta.first, currentItemCoord.second - delta.second)
                        updated = true
                    }
                }
            }
        }
    }

    return updated
}

fun main() {
    input = readInput()

    fun part1(): Pair<Int, Int> {
        while (knownCoordinates["SHOVEL"] == null) {
            updateData()
        }
        return knownCoordinates["SHOVEL"]!!
    }

    fun part2(): Pair<Int, Int> {
        val ctx = Context()
        val solver = ctx.mkSolver()
        val constants = HashMap<String, Expr<RealSort>>()
        for (line in input) {
            val item = line.split(" is ")[0]
            val direction = line.split(" is ")[1].split(" ")
            ctx.addItemVariables(item, constants)
            when (direction[0]) {
                "between" -> {
                    val itemLeft = direction[1]
                    val itemRight = direction[3]
                    ctx.addItemVariables(itemLeft,  constants)
                    ctx.addItemVariables(itemRight, constants)
                    solver.add(ctx.mkEq(
                        ctx.mkAdd(constants["x_$item"], constants["x_$item"]),
                        ctx.mkAdd(constants["x_$itemLeft"], constants["x_$itemRight"]),
                    ))

                    solver.add(ctx.mkEq(
                        ctx.mkAdd(constants["y_$item"], constants["y_$item"]),
                        ctx.mkAdd(constants["y_$itemLeft"], constants["y_$itemRight"]),
                    ))
                }
                "at" -> {
                    val (itemX, itemY) = parseCoord(direction[1])
                    solver.add(ctx.mkEq(
                        constants["x_$item"],
                        ctx.mkInt(itemX)
                    ))
                    solver.add(ctx.mkEq(
                        constants["y_$item"],
                        ctx.mkInt(itemY)
                    ))
                }
                else -> {
                    val (deltaX, deltaY) = parseCoord(direction[0])
                    val otherItem = direction[2]
                    ctx.addItemVariables(otherItem, constants)
                    solver.add(ctx.mkEq(
                        constants["x_$item"],
                        ctx.mkAdd(ctx.mkInt(deltaX), constants["x_$otherItem"])
                    ))
                    solver.add(ctx.mkEq(
                        constants["y_$item"],
                        ctx.mkAdd(ctx.mkInt(deltaY), constants["y_$otherItem"])
                    ))
                }
            }
        }

        solver.check()

        return Pair(
            solver.model.getConstInterp(constants["x_X"]).toString().toInt(),
            solver.model.getConstInterp(constants["y_X"]).toString().toInt()
        )
    }

    println(part1())
    println(part2())
}