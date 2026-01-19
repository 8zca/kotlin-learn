import kotlinx.coroutines.*

// runBlocking は呼び出しスレッドをブロックするため、android uiスレッドなどでは使わない
fun main() = runBlocking {
  launch {
    delay(1000L)
    println("World!")
  }

  launch {
    delay(500L)
    println("Kotlin!")
  }

  println("Hello")
}
