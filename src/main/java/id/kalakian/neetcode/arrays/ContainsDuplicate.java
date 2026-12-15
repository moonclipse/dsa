package id.kalakian.neetcode.arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// https://neetcode.io/problems/duplicate-integer/question?list=neetcode150
// multiple ways: brute force nested loop, seen numbers, sort first, use distinct length
class ContainsDuplicate {

  boolean hasDuplicate(int[] nums) {
    return containsDuplicateSet(nums);
  }

  // O(n^2)
  private boolean containsDuplicateNestedLoop(int[] nums) {
    for (int i = 0; i < nums.length - 1; i++) {
      for (int j = i + 1; j < nums.length; j++) {
        if (nums[i] == nums[j]) {
          return true;
        }
      }
    }
    return false;
  }

  // O(n)
  private boolean containsDuplicateHash(int[] nums) {
    Map<Integer, Integer> seenNumbers = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
      if (seenNumbers.containsKey(nums[i])) {
        return true;
      } else {
        seenNumbers.put(nums[i], i);
      }
    }
    return false;
  }

  // O(n)
  private boolean containsDuplicateSet(int[] nums) {
    Set<Integer> seenNumbers = new HashSet<>();
    for (int num : nums) {
      if (seenNumbers.contains(num)) {
        return true;
      } else {
        seenNumbers.add(num);
      }
    }
    return false;
  }
}
