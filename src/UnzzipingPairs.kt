fun main() {
    val zipped = listOf(1 to "a", 2 to "b")
    val (nums, letters) = zipped.unzip()
    println(nums)
    println(letters)
}