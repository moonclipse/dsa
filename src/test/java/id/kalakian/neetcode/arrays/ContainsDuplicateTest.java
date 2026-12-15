package id.kalakian.neetcode.arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ContainsDuplicateTest {
  ContainsDuplicate containsDuplicate = new ContainsDuplicate();

  @Test
  void shouldReturnTrue() {
    int[] nums = {1, 2, 3, 3};

    Assertions.assertTrue(containsDuplicate.hasDuplicate(nums));
  }

  @Test
  void shouldReturnFalse() {
    int[] nums = {1, 2, 3, 4};

    Assertions.assertFalse(containsDuplicate.hasDuplicate(nums));
  }
}
