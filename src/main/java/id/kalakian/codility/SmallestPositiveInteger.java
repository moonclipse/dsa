package id.kalakian.codility;

import java.util.Arrays;

class SmallestPositiveInteger {

  int solution(int[] A) {
    Arrays.sort(A);
    int max = Arrays.stream(A).max().orElse(0);

    return 0;
  }
}
