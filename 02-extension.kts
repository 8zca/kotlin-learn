fun String.kaibun(): Boolean {
  var res = this.reversed()
  return this == res
}

fun main() {
  // immutable
  val str = "kotlintest"
  println(str.kaibun()) // false
}
