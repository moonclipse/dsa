package id.kalakian.neetcode.twopointers;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ValidPalindromeTest {
  ValidPalindrome validPalindrome = new ValidPalindrome();

  @Test
  void shouldReturnTrue() {
    String s = "Was it a car or a cat I saw?";

    Assertions.assertTrue(validPalindrome.isPalindrome(s));
  }

  @Test
  void shouldReturnFalse() {
    String s = "tab a cat";

    Assertions.assertFalse(validPalindrome.isPalindrome(s));
  }
}
