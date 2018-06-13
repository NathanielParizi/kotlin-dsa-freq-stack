class FreqStack {
    private val counts = HashMap<Int,Int>()
    private val levels = ArrayList<ArrayDeque<Int>>()
    fun push(x: Int) {
        val count = counts.getOrDefault(x,0) + 1
        counts[x] = count
        if (count > levels.size) levels.add(ArrayDeque())
        levels[count-1].addLast(x)
    }
    fun pop(): Int {
        val level = levels.last()
        val x = level.removeLast()
        val count = levels.size
        if (level.isEmpty()) levels.removeAt(levels.lastIndex)
        if (count == 1) counts.remove(x) else counts[x] = count-1
        return x
    }
}

fun main() {
    val s = FreqStack()
    listOf(5,7,5,7,4,5).forEach(s::push)
    println(listOf(s.pop(),s.pop()))
}
