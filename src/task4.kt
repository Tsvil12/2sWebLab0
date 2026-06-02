fun main(args: Array<String>) {
    val words = args.flatMap { it.split(Regex("\\s+")) }
    val freq = words.groupingBy { it }.eachCount()
    val sortedWords = freq.keys.sorted()
    sortedWords.forEach { println("$it ${freq[it]}") }
}
