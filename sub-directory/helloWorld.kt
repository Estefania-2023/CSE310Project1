fun main() {
    println("Hello! How are you?")

    val response = readLine() ?: "No response"
    println("You said: $response")

    println("Do you want to play rock, paper, scissors?")
    val playResponse = readLine() ?: ""

    if (playResponse.equals("yes", ignoreCase = true)) {
        println("Great! Let's play!")

        println("Choose rock, paper, or scissors:")
        val userChoice = readLine()?.lowercase()

        val options = listOf("rock", "paper", "scissors")
        val computerChoice = options.random()

        println("Computer chose: $computerChoice")

        if (userChoice == "rock") {
            if (computerChoice == "scissors") {
                println("You win!")
            } else if (computerChoice == "paper") {
                println("You lose!")
            } else {
                println("It's a tie!")
            }
        } else if (userChoice == "paper") {
            if (computerChoice == "rock") {
                println("You win!")
            } else if (computerChoice == "scissors") {
                println("You lose!")
            } else {
                println("It's a tie!")
            }
        } else if (userChoice == "scissors") {
            if (computerChoice == "paper") {
                println("You win!")
            } else if (computerChoice == "rock") {
                println("You lose!")
            } else {
                println("It's a tie!")
            }
        } else {
            println("Invalid choice. Please restart and try again.")
        }

    } else {
        println("No worries! Maybe next time.")
    }
}
