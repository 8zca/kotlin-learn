// inlineは関数呼び出しがコードに展開されるためオーバーヘッドがない
// ただし簡単な関数に限る。
// 高階関数でラムダを渡すときによく使われる
inline fun <T> doSomething(value: T, action: (T) -> Unit) {
  action(value)
}

fun main() {
  doSomething(1) { value ->
    println(value)
  }
}
