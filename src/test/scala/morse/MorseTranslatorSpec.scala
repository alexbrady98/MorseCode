
package morse

import org.scalatest.funsuite.AnyFunSuite

class MorseTranslatorSpec extends AnyFunSuite {
  test("English to Morse") {
    assert(MorseTranslator.englishToMorse("SOS") == "... --- ...")
  }

  test("Morse to English") {
    assert(MorseTranslator.morseToEnglish("... --- ...") == "SOS")
  }

  test("Auto translate English") {
    assert(MorseTranslator.autoTranslate("HELLO") contains ".-..")
  }

  test("Auto translate Morse") {
    assert(MorseTranslator.autoTranslate(".... . .-.. .-.. ---") == "HELLO")
  }
}