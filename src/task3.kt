fun main(args: Array<String>) {
    val words = args.flatMap { it.split(Regex("\\s+")) }
    words.distinct().sorted().forEach { println(it) }
}
