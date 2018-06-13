object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        val s = FreqStack()
        listOf(5,7,5,7,4,5).forEach(s::push)
        check(List(6) { s.pop() } == listOf(5,7,5,4,7,5))
        println("Tests passed")
    }
}
