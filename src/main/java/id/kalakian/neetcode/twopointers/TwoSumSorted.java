package id.kalakian.neetcode.twopointers;

// https://neetcode.io/problems/two-integer-sum-ii/question?list=neetcode150
class TwoSumSorted {

  // O(n)
  // - sorted array
  // - nums[0] is the smallest
  // - nums[n-1] is the largest
  // - we need a pair
  // - if nums[0] + nums[n-1] > target -> move left because the sum is bigger
  //  - move left to decrease the sum
  // - if nums[0] + nums[n-1] > target -> move right because the sum is smaller
  //  - move right to increase the sum
  int[] twoSum(int[] numbers, int target) {
    int left = 0;
    int right = numbers.length - 1;
    while (left < right) {
      if (numbers[left] + numbers[right] > target) {
        right--;
      } else if (numbers[left] + numbers[right] < target) {
        left++;
      } else {
        return new int[] {left + 1, right + 1};
      }
    }
    return new int[] {};
  }
}
