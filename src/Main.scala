import scala.util.Random

object Main {
  def main(args: Array[String]): Unit = {
    val numbers: List[Int] = List.fill(20)(Random.nextInt(10))

    println(s"Исходный список: $numbers")

    val duplicates: List[Int] = numbers
      .groupBy(identity)
      .filter { case (_, occurrences) => occurrences.length > 1 }
      .keys
      .toList

    println(s"Элементы, встречающиеся более одного раза (без повторов): $duplicates")
  }
}