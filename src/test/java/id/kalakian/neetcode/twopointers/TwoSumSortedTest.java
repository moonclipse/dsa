package id.kalakian.neetcode.twopointers;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TwoSumSortedTest {
  TwoSumSorted twoSumSorted = new TwoSumSorted();

  @Test
  void shouldReturnOneAndTwo() {
    int[] numbers = new int[] {1, 2, 3, 4};

    Assertions.assertArrayEquals(new int[] {1, 2}, twoSumSorted.twoSum(numbers, 3));
  }
}
