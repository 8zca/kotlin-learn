// Generic の変異 (Variance) の例: out (共変) と in (反変)

open class Animal(val name: String)
class Dog(name: String) : Animal(name)
class Cat(name: String) : Animal(name)

// --- out (共変: Covariance) ---
// Producer (生産者) として振る舞う。T を戻り値として取り出すことはできるが、引数として受け取ることはできない。
class Producer<out T>(val item: T) {
  fun produce(): T {
    return item
  }
  // fun consume(item: T) { } // コンパイルエラー: T は 'out' なので引数（in-position）に使えない
}

// --- in (反変: Contravariance) ---
// Consumer (消費者) として振る舞う。T を引数として受け取ることはできるが、戻り値として返すことはできない（Any? になる）。
class Consumer<in T> {
  fun consume(item: T) {
    println("Consuming: $item")
  }
  // fun produce(): T { ... } // コンパイルエラー: T は 'in' なので戻り値（out-position）に使えない
}

fun main() {
  // 1. out の例: Dog は Animal なので、Producer<Dog> は Producer<Animal> に代入できる
  val dogProducer: Producer<Dog> = Producer(Dog("Pochi"))
  val animalProducer: Producer<Animal> = dogProducer // 共変性のおかげでOK
  println("Produced: ${animalProducer.produce().name}")

  // 2. in の例: Animal を消費できるものは Dog も消費できるので、Consumer<Animal> は Consumer<Dog> に代入できる
  val animalConsumer: Consumer<Animal> = Consumer()
  val dogConsumer: Consumer<Dog> = animalConsumer // 反変性のおかげでOK
  dogConsumer.consume(Dog("Hachi"))

  println("Success!")
}
