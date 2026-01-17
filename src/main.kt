data class Task(
    val id: Int,
    var description: String,
    var completed: Boolean = false
)

class TaskManager {

    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    fun addTask(description: String) {
        val task = Task(nextId, description)
        tasks.add(task)
        nextId++
        println("Task added successfully.")
    }

    fun listTasks() {
        if (tasks.isEmpty()) {
            println("No tasks available.")
            return
        }

        for (task in tasks) {
            val status = if (task.completed) "Completed" else "Pending"
            println("${task.id}. ${task.description} [$status]")
        }
    }

    fun completeTask(id: Int) {
        val task = tasks.find { it.id == id }
        if (task != null) {
            task.completed = true
            println("Task marked as completed.")
        } else {
            println("Task not found.")
        }
    }

    fun removeTask(id: Int) {
        val removed = tasks.removeIf { it.id == id }
        if (removed) {
            println("Task removed successfully.")
        } else {
            println("Task not found.")
        }
    }
}

fun main() {

    val taskManager = TaskManager()
    var running = true

    while (running) {
        println("\n--- Task Manager ---")
        println("1. Add Task")
        println("2. List Tasks")
        println("3. Complete Task")
        println("4. Remove Task")
        println("5. Exit")
        print("Choose an option: ")

        val choice = readLine()?.toIntOrNull()

        if (choice == 1) {
            print("Enter task description: ")
            val description = readLine() ?: ""
            taskManager.addTask(description)

        } else if (choice == 2) {
            taskManager.listTasks()

        } else if (choice == 3) {
            print("Enter task ID to complete: ")
            val id = readLine()?.toIntOrNull()
            if (id != null) {
                taskManager.completeTask(id)
            } else {
                println("Invalid ID.")
            }

        } else if (choice == 4) {
            print("Enter task ID to remove: ")
            val id = readLine()?.toIntOrNull()
            if (id != null) {
                taskManager.removeTask(id)
            } else {
                println("Invalid ID.")
            }

        } else if (choice == 5) {
            println("Goodbye!")
            running = false

        } else {
            println("Invalid option. Please try again.")
        }
    }
}

