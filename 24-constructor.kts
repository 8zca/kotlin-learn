class Person(val name: String) { 
  // 初期化は順番に実行される
  val firstProperty = "First property: $name".also(::println)

  init {
    println("First init block that prints $name")
  }

  val secondProperty = "Second property: ${name.length}".also(::println)

  init {
    println("Second init block that prints ${name.length}")
  }
}

fun main() {
  println("--- Creating Person ---")
  val person = Person("Alice")
}

/*
First property: Alice
First init block that prints Alice
Second property: 5
Second init block that prints 5
*/   
