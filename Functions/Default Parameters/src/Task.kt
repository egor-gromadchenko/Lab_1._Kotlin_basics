// TODO: Додайте значення за замовчуванням "Guest" для параметра name
fun greetUser(name: String): String {
    return "Welcome, $name!"
}

fun callGreet(): String {
    return greetUser("Guest") // Цей виклик має запрацювати після вашої зміни
}