fun main() {
  // ruby と同じで条件を式として使える
  val res = if (true) "true" else "false"

  val state = 1
  val res2 = when (state) {
    1 -> "one"
    2 -> "two"
    else -> "other"
  }

  println(res2)
}
