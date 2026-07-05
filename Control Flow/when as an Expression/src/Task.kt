fun trafficLightAction(color: String): String {
    // TODO: Поверніть результат виразу when (color) { ... }
    return when (color) {
        "Red" -> "Stop"
        "Green" -> "Go"
        "Yellow" -> "Wait"
        else -> "Error"
    }
    }