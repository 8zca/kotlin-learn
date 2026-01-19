fun divide(a: Int, b: Int): Result<Int> {
  return if (b == 0) {
    Result.failure(Exception("Cannot divide by zero"))
  } else {
    Result.success(a / b)
  }
}

fun main() {
  val result = divide(1, 0)

  result.onSuccess {
    println("Success: $it")
  }.onFailure {
    println("Failure: ${it.message}")
  }
}
