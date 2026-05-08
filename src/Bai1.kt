fun main() {
    println("Hello Word!")

    val age = "5"
    println("You are already $age")

    val Newage = 5
    println("You are already $Newage")

    val name = "Rover"
    println("You are already $age days old, $name!")

    var roll = "6"
    var rolledValue: Int = 4
    var newroll = 6
    println("$roll + $rolledValue") //6 + 4
    println("${roll + rolledValue}") //64
    println("${newroll + rolledValue}") //10
    println("$newroll + $rolledValue") // 6+4

    println("CÁC DẠNG FUNCTION") //Các dạng FUnction
    fun printHello () {
        println ("Hello Kotlin")
    }
    printHello()

    fun printBorder(border: String, timesToRepeat: Int) {
        repeat(timesToRepeat) {
            print(border)
        } // hàm ko trả về giá trị
        println()
    }
    printBorder("accde/d", 4)

    fun roll(): Int {
        val randomNumber = (1..6).random()
        return randomNumber
    } // hàm trả về giá trị phải khai báo kểu dữ liệu
    println(roll())

    fun Newroll() = (1..6).random()
    println(Newroll())

    println("IF ELSE") //IF ELSE
    val num = 4
    if (num > 4) {
        println("The variable is greater than 4")
    } else if (num == 4) {
        println("The variable is equal to 4")
    } else {
        println("The variable is less than 4")
    }

    println("WHEN") //When tương tự swtich case
    val rollResult = 10
    when (rollResult) {
        0 -> println("You won!")
        1 -> println("So sorry! You rolled a 1. Try again!")
        2 -> println("Sadly, you rolled a 2. Try again!")
        3 -> println("Unfortunately, you rolled a 3. Try again!")
        4 -> println("No luck! You rolled a 4. Try again!")
        5 -> println("Don't cry! You rolled a 5. Try again!")
        6 -> println("Apologies! you rolled a 6. Try again!")
       // in 1..6 -> println("Try again!") 1 cách viết khác ngắn gọn
        else -> println("You rolled a very big number: $rollResult!") // xử lý trường hợp ngoài
    }

    println("CLASS") //Class
    val Myfirstdice = Dice()
    Myfirstdice.roll()

    val Myseconddice = NewDice(7)
    println(Myseconddice.roll())

}
