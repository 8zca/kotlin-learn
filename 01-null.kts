fun main() {
  // var は mutable, val は immutable
  var nonNull: String = "Hello"
  var nullable: String? = "Hello"

  // TSと一緒
  println(nullable?.length)

  nullable = null

  // ?? 相当
  println(nullable ?: "default")

  // ! 相当(無視)
  println(nullable!!)
}

// kotlinc -script <filename>.kts
