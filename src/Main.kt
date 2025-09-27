//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    print("Введите строку: ")
    val text = readln()

    val sortedChars = text.toCharArray().sorted()

    println("Результат:")
    var currentChar = sortedChars.firstOrNull() ?: return
    var count = 1

    for (i in 1 until sortedChars.size) {
        if (sortedChars[i] == currentChar) {
            count++
        } else {
            println("$currentChar - $count")
            currentChar = sortedChars[i]
            count = 1
        }
    }
    println("$currentChar - $count")
}