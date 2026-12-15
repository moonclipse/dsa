package id.kalakian.neetcode.binarysearch;

class BinarySearch {

  // -1, 0, 2, 4, 6, 8
  // 3
  // 4
  int search(int[] nums, int target) {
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
