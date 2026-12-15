package id.kalakian.neetcode.twopointers;

// https://neetcode.io/problems/is-palindrome/question?list=neetcode150
class ValidPalindrome {

  boolean isPalindrome(String s) {
    // return isPalindromeReverse(s);
    return isPalindromeTwoPointers(s);
  }

  private boolean isPalindromeReverse(String s) {
    String alphanumericS = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    StringBuilder sb = new StringBuilder(alphanumericS);
    String reversedS = sb.reverse().toString();
    return alphanumericS.equals(reversedS);
  }

  private boolean isPalindromeTwoPointers(String s) {
    String alphanumericS = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    char[] sCharacters = alphanumericS.toCharArray();
    int i = 0;
    int j = sCharacters.length - 1;
    boolean palindrome = true;

    while (palindrome && i < j) {
      if (sCharacters[i] == sCharacters[j]) {
        i++;
        j--;
      } else {
        palindrome = false;
      }
    }

    return palindrome;
  }
}
