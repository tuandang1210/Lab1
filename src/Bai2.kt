import kotlin.math.PI

//lớp trừa tượng làm khung lớp con hoàn thiện nó
abstract class Dwelling() {
    abstract val buildingMaterial: String
    abstract fun floorArea(): Double
}

class SquareCabin(val length: Double) : Dwelling() {
    override val buildingMaterial = "Gỗ"

    override fun floorArea(): Double {
        return length * length
    }
}

// lớp kế thừa làm lớp cha, lớp con kế thừa có thể sử dụng lại tính năng lớp cha
open class RoundHut(val residents: Int) {
    fun info() {
        println("Đây là nhà tròn với $residents cư dân.")
    }
}

class RoundTower(residents: Int, val floors: Int) : RoundHut(residents) {
    fun towerInfo() {
        println("Đây là tháp tròn có $floors tầng.")
    }
}

fun calculateArea(radius: Double): Double {
    return PI * radius * radius
}

fun main() {
    //Hàm trừa tượng
    val a = SquareCabin(3.0)
    println("${a.buildingMaterial} là chất liệu của a, " +
            "${a.floorArea()} là diện tích của a")

    with(a) {
        println("${buildingMaterial}")
        println("${floorArea()}")
    }

    //Hàm kế thừa
    val b = RoundTower(3, 4)
    b.towerInfo()
    b.info()

    //Danh sách
    val numbers = listOf(1, '2', 3, 4, 5, 6)
    println(numbers.size)
    println(numbers)
    println(numbers.reversed())

    val entrees = mutableListOf<String>()
    entrees.add("spaghetti")
    println(entrees)
    entrees[0] = "lasagna"
    println(entrees)
    entrees.remove("lasagna")
    println(entrees)

    //Vòng lặp
    for (x in numbers) {
        print(x)
    }
    println()
    var index = 0
    while (index < numbers.size) {
        print(numbers[index])
        index++
    }
    println()

    //Chuỗi
    val name = "Android"
    println(name.length)

    println(calculateArea(3.0))

}
