import scala.util.Random

object NormalizeList extends App {
  val random = new Random()
  val listSize = 10
  val numbers: List[Double] = List.fill(listSize)(random.nextInt(100).toDouble)
  
  println(s"Сгенерированный список: $numbers")
  
  def normalize(list: List[Double]): List[Double] = {
    list match {
      case Nil => Nil 
      case _ =>
        val maxValue = list.max
        if (maxValue == 0) list else list.map(_ / maxValue)
    }
  }
  
  val normalizedList = normalize(numbers)
  println(s"Нормализованный список: $normalizedList")
}
