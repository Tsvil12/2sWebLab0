fun main(args: Array<String>) {
    val words = args.flatMap { it.split(Regex("\\s+")) }
    val freq = words.groupingBy { it }.eachCount()
    val sorted = freq.entries.sortedWith(
        compareByDescending<Map.Entry<String, Int>> { it.value }
            .thenBy { it.key }
    )
    sorted.forEach { println("${it.key} ${it.value}") }
}
