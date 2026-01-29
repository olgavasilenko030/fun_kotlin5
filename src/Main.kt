
fun main() {
    println("Задача 1")
    val text: String = "Привет"

    text?.let {
        it.printLength()
    }

    println("Задача 2")
    val box = Box().apply {
        width = 12
        height = 8
    }.also {
        println("Объект создан")
        println("Данные объекта: $it")
    }

    println("Площадь: ${box.area()}")
}
fun String.printLength(){
    println("Длина строки: ${this.length}")
}
fun Box.area(): Int = width * height
