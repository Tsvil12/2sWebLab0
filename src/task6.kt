fun main(args: Array<String>) {
    val input = if (args.isEmpty()) {
        generateSequence { readLine() }.joinToString(" ")
    } else {
        args.joinToString(" ")
    }
    val words = input.split(Regex("\\s+")).filter { it.isNotEmpty() }
    val freq = words.groupingBy { it }.eachCount()
    val sorted = freq.entries.sortedWith(
        compareByDescending<Map.Entry<String, Int>> { it.value }
            .thenBy { it.key }
    )
    sorted.forEach { println("${it.key} ${it.value}") }
}
