package id.kalakian.neetcode.arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ValidAnagramTest {
  ValidAnagram validAnagram = new ValidAnagram();

  @Test
  void shouldReturnTrue() {
    String s = "racecar";
    String t = "carrace";

    Assertions.assertTrue(validAnagram.isAnagram(s, t));
  }

  @Test
  void shouldReturnFalse() {
    String s = "jar";
    String t = "jam";

    Assertions.assertFalse(validAnagram.isAnagram(s, t));
  }

  @Test
  void shouldReturnTrueSingleChar() {
    String s = "x";
    String t = "x";

    Assertions.assertTrue(validAnagram.isAnagram(s, t));
  }
}
