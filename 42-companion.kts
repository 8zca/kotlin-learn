class Person(val name: String) {
  // static 相当
  companion object {
    // 定数(constでコンパイル時定数)
    const val DEFAULT_NAME = "Alice"
    fun create(name: String): Person {
      return Person(name)
    }
  }
}

fun main() {
  val person = Person.create("Alice")
  println(person.name)
}
