data class Person(var name: String, var age: Int)

fun main() {
  val person = Person("Alice", 30)

  // apply: オブジェクトの設定や変更を行い、そのオブジェクト自体を返す
  val person2 = person.apply {
    name = "Bob"
    age = 25
  }
  println(person2)

  // with: オブジェクトに対して一連の操作を行い、最後に結果を返す
  val person3 = with(person) {
    name = "Charlie"
    age = 35
    this // 最後に返す値を明示的に書く。personじゃなくても文字列を返してもOK
  }
  println(person3)
}

/*
Domain / UseCase / UiState：完全コンストラクタ（+ val）
UI部品 / 3rd party / Java系：apply OK
既存オブジェクトに apply で更新：原則禁止（代わりに copy or 明示メソッド）
*/
