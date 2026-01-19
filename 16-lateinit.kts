class MyClass {
  // あとで必ず初期化されることが保証されている変数(nullable にしておく必要がない)
  lateinit var name: String

  fun setup() {
    name = "Alice"
  }

  fun printName() {
    if (this::name.isInitialized) {
      println(name)
    } else {
      println("name is not initialized")
    }
  }
}

fun main() {
  val myClass = MyClass()
  println(myClass.printName())
  myClass.setup()
  println(myClass.printName())
}
