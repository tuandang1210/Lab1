fun main() {
    val numbers = listOf(0, 3, 8, 4, 0, 5, 5, 8, 9, 2)
    val setOfNumbers = numbers.toSet()
    println("Danh sach " + numbers)
    println("NHom " + setOfNumbers) // bỏ các phần tử trùng lặp

    val set1 = setOf(1,2,3) //ko thay đổi
    val set2 = mutableSetOf(3, 4, 5) //có thể thay đổi
    println("set1  $set1  ,set2 $set2")
    set2.add(6)
    set2.remove(3)
    println("set2 sau khi thêm và xóa " + set2)

    println("điểm chung" + set1.intersect(set2))
    println("hợp nhất "+set1.union(set2))

    // dạng từ điển giống python key-value
    val peopleAges = mutableMapOf<String, Int>(
        "Fred" to 30,
        "Ann" to 23
    )
    println(peopleAges)
    println(peopleAges["Ann"])
    peopleAges.put("Barbara", 50)
    println(peopleAges["Barbara"])

    println(peopleAges.map { "${it.key} is ${it.value}" }.joinToString(", ") ) // gộp từ điển thành 1 chuỗi bằng ,

    val filteredNames = peopleAges.filter { it.key.length < 4 } // lọc dữ liệu theo điều kiện
    println(filteredNames)

    val words = listOf("about", "acute", "balloon", "best", "brief", "class")
    val filteredWords = words.filter { it.startsWith("b", ignoreCase = true) }
        .shuffled() // [balloon, brief, best] thay đổi thứ tụ ngẫu nhiên
        .take(2) // [brief, balloon] lấy 2 phần tử đầu tiên
        .sorted() // [balloon, brief] sắp xếp
    println(filteredWords)

    val triple: (Int) -> Int = { a -> a * 3 } //khai báo biến kiểu hàm
    println(triple(5))


}