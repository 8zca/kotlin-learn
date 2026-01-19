object Counter {
  var count = 0
  fun increment() {
    count++
  }
}

fun main() {
  Counter.increment()
  println(Counter.count)
  Counter.increment()
  println(Counter.count)
}
