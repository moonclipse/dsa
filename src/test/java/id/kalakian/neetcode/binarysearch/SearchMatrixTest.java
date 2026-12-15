package id.kalakian.neetcode.binarysearch;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

@Disabled
class SearchMatrixTest {
  SearchMatrix searchMatrix = new SearchMatrix();

  @Test
  void shouldReturnFound() {
    int[][] matrix =
        new int[][] {
          {1, 2, 4, 8},
          {10, 11, 12, 13},
          {14, 20, 30, 40}
        };

    Assertions.assertTrue(searchMatrix.searchMatrix(matrix, 10));
  }

  @Test
  void shouldReturnNotFound() {
    int[][] matrix =
        new int[][] {
          {1, 2, 4, 8},
          {10, 11, 12, 13},
          {14, 20, 30, 40}
        };

    Assertions.assertFalse(searchMatrix.searchMatrix(matrix, 15));
  }

  // [[1,3,5,7],[10,11,16,20],[23,30,34,50]]
  @Test
  void shouldReturnTrue() {
    int[][] matrix =
        new int[][] {
          {1, 3, 5, 7},
          {10, 11, 16, 20},
          {23, 30, 34, 50}
        };

    Assertions.assertTrue(searchMatrix.searchMatrix(matrix, 11));
  }

  @Test
  void shouldReturnFalse() {
    int[][] matrix = new int[][] {{1}};

    Assertions.assertFalse(searchMatrix.searchMatrix(matrix, 0));
  }
}
