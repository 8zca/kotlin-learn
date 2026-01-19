fun main() {
  // rspecでいうletみたいなもの
  val name: String by lazy {
    println("Calculating name...")
    "Alice"
  }

  println(name)
  println(name)
}
