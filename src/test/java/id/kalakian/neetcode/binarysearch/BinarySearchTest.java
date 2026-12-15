package id.kalakian.neetcode.binarysearch;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class BinarySearchTest {
  BinarySearch binarySearch = new BinarySearch();

  @Test
  void shouldReturnIndex() {
    int[] nums = new int[] {-1, 0, 2, 4, 6, 8};

    Assertions.assertEquals(3, binarySearch.search(nums, 4));
  }

  @Test
  void shouldReturnNotFound() {
    int[] nums = new int[] {-1, 0, 2, 4, 6, 8};

    Assertions.assertEquals(-1, binarySearch.search(nums, 3));
  }

  @Test
  void shouldReturnFound() {
    int[] nums = new int[] {5};

    Assertions.assertEquals(0, binarySearch.search(nums, 5));
  }
}
