class Person(name: String, age: Int) {
  var name: String = name
  // 大文字に変換
  get() = field.uppercase()
  set(value) {
    // バリデーションなど
    field = value
  }
}

fun main() {
  val person = Person("Alice", 30)
  println(person.name)
}
