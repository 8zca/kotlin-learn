fun main() {
  val obj: Any = "Hello"

  // safe cast(キャスト失敗時にnullを返す)
  val str = obj as? String
  println(str)

  // unsafe cast(キャスト失敗時に例外を投げる)
  val str2 = obj as String
  println(str2)
}
