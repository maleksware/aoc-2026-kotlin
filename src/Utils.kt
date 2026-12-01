import kotlin.io.path.Path
import kotlin.io.path.readText

fun readInput(): List<String> {
    return Path("src/input.txt").readText().trim().lines();
}