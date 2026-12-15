package id.kalakian.neetcode.arrays;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// https://neetcode.io/problems/is-anagram/question?list=neetcode150
class ValidAnagram {

  boolean isAnagram(String s, String t) {
    return isAnagramFrequency(s, t);
  }

  // O(nlogn + mlogm) sorting is log n
  private boolean isAnagramSort(String s, String t) {
    char[] sCharacters = s.toCharArray();
    char[] tCharacters = t.toCharArray();
    Arrays.sort(sCharacters);
    Arrays.sort(tCharacters);
    return Arrays.equals(sCharacters, tCharacters);
  }

  // O(n + m)
  private boolean isAnagramFrequency(String s, String t) {
    Map<Character, Long> sCharacterFrequency =
        s.chars()
            .mapToObj(characterInt -> (char) characterInt)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

    Map<Character, Long> tCharacterFrequency =
        t.chars()
            .mapToObj(characterInt -> (char) characterInt)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

    return sCharacterFrequency.equals(tCharacterFrequency);
  }
}
