package id.kalakian.neetcode.binarysearch;

class SearchMatrix {

  // i think there are two possible ways:
  // 1. flat the matrix and make it a 1-d array then run a binary search [row, col, val]
  // 2. nested binary search: search for the possible row then search the row
  boolean searchMatrix(int[][] matrix, int target) {
    int row = searchRow(matrix, target);
    int col = binarySearch(matrix[row], target);
    return col != -1;
  }

  // [[1,3,5,7],[10,11,16,20],[23,30,34,50]]
  private int searchRow(int[][] matrix, int target) {
    int top = 0;
    int bottom = matrix.length - 1;
    int mid = 0;

    while (top <= bottom) {
      mid = (top + bottom) / 2;
      System.out.println("top: " + top + " bottom: " + bottom + " mid: " + mid);
      if (target < matrix[mid][0]) {
        bottom = mid - 1;
      } else if (target > matrix[mid][0]) {
        top = mid + 1;
      } else {
        return mid;
      }
    }

    return bottom;
  }

  private int binarySearch(int[] nums, int target) {
    int left = 0;
    int right = nums.length - 1;
    int mid = 0;
    boolean found = false;

    while (!found && left <= right) {
      mid = (left + right) / 2;
      if (target < nums[mid]) {
        right = mid - 1;
      } else if (target > nums[mid]) {
        left = mid + 1;
      } else {
        found = true;
      }
    }

    return found ? mid : -1;
  }
}
