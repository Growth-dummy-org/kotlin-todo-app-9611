// Kotlin todo application (build variant 4)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Todo(val id: Int, val name: String, val status: String? = null)

fun main() {
    val items = mutableListOf<Todo>()
    items.add(Todo(1, "first"))

    val first: Todo? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
