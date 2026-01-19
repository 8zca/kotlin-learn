sealed class Result {
  data class Success(val data: String) : Result()
  data class Error(val message: String) : Result()
}

fun main() {
  val result = Result.Success("Hello")

  // sealed classを使うとwhenで網羅チェックができるため、elseが不要
  when (result) {
    is Result.Success -> println(result.data)
    is Result.Error -> println(result.message)
  }
}
