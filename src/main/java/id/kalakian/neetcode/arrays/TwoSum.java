package id.kalakian.neetcode.arrays;

import java.util.HashMap;
import java.util.Map;

// https://neetcode.io/problems/two-integer-sum/question?list=neetcode150
class TwoSum {

  int[] twoSum(int[] nums, int target) {
    //    return twoSumNestedLoop(nums, target);
    return twoSumDifference(nums, target);
  }

  // O(n^2)
  int[] twoSumNestedLoop(int[] nums, int target) {
    for (int i = 0; i < nums.length; i++) {
      for (int j = i + 1; j < nums.length; j++) {
        if (nums[i] + nums[j] == target) {
          return new int[] {i, j};
        }
      }
    }
    return new int[] {-1, -1};
  }

  // O(n)
  int[] twoSumDifference(int[] nums, int target) {
    Map<Integer, Integer> differences = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
      int difference = target - nums[i];
      if (differences.containsKey(difference)) {
        return new int[] {differences.get(difference), i};
      } else {
        differences.put(nums[i], i);
      }
    }
    return new int[] {-1, -1};
  }
}
