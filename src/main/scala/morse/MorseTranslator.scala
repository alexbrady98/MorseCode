package morse

object MorseTranslator {
    // Lookup table for each letter and its corresponding morse code 
  private val table: Map[Char, String] = Map(
    'A' -> ".-", 'B' -> "-...", 'C' -> "-.-.", 'D' -> "-..", 'E' -> ".",
    'F' -> "..-.", 'G' -> "--.", 'H' -> "....", 'I' -> "..", 'J' -> ".---",
    'K' -> "-.-", 'L' -> ".-..", 'M' -> "--", 'N' -> "-.", 'O' -> "---",
    'P' -> ".--.", 'Q' -> "--.-", 'R' -> ".-.", 'S' -> "...", 'T' -> "-",
    'U' -> "..-", 'V' -> "...-", 'W' -> ".--", 'X' -> "-..-", 'Y' -> "-.--",
    'Z' -> "--..",
    '0' -> "-----", '1' -> ".----", '2' -> "..---", '3' -> "...--",
    '4' -> "....-", '5' -> ".....", '6' -> "-....", '7' -> "--...",
    '8' -> "---..", '9' -> "----."
  )

// Look up table which is the opposite of the above 
 private val reverse: Map[String, Char] = table.map(_.swap)

// Convert english into the morse code 
// First to uppercase, then split 
// Then map each character to its morse code
// Join with " "

  def englishToMorse(text: String): String =
    text.trim.toUpperCase.split("\\s+").map { word =>
      word.map(ch => table.getOrElse(ch, ch.toString)).mkString(" ")
    }.mkString(" / ")

    // Split by slash which is the word boundary in morse code
    // Then split by space for the letters
    // Finally, map each morse code to its corresponding character
    def morseToEnglish(code: String): String =
    code.trim.split("\\s*/\\s*").map { word =>
      word.trim.split("\\s+").map(ch => reverse.getOrElse(ch, '?')).mkString
    }.mkString(" ")

    // Autodetect whether the input is Morse or English
    // Check if the string contains only characteristic morse code symbols
    
  def autoTranslate(input: String): String = {
    val isMorse = input.forall(ch => ch.isWhitespace || ch == '.' || ch == '-' || ch == '/')
    if (isMorse) morseToEnglish(input) else englishToMorse(input)
  }
}
