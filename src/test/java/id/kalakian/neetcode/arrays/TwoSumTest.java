package id.kalakian.neetcode.arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TwoSumTest {
  TwoSum twoSum = new TwoSum();

  @Test
  void shouldReturnIndex0AndIndex1() {
    int[] nums = new int[] {3, 4, 5, 6};

    Assertions.assertArrayEquals(new int[] {0, 1}, twoSum.twoSum(nums, 7));
  }

  @Test
  void shouldReturnIndex0AndIndex2() {
    int[] nums = new int[] {4, 5, 6};

    Assertions.assertArrayEquals(new int[] {0, 2}, twoSum.twoSum(nums, 10));
  }

  @Test
  void shouldReturnFound() {
    int[] nums = new int[] {5, 5};

    Assertions.assertArrayEquals(new int[] {0, 1}, twoSum.twoSum(nums, 10));
  }
}
