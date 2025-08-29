
package morse

object Cli {
  def main(args: Array[String]): Unit = {
    if (args.isEmpty) {
      println("Usage: enc <text> | dec <morse> | auto <input>")
      sys.exit(1)
    }
    val mode = args.head.toLowerCase
    val text = args.tail.mkString(" ")
    val result = mode match {
      case "enc" => MorseTranslator.englishToMorse(text)
      case "dec" => MorseTranslator.morseToEnglish(text)
      case "auto" => MorseTranslator.autoTranslate(text)
      case _ => "Invalid mode. Use enc, dec, or auto."
    }
    println(result)
  }
}
