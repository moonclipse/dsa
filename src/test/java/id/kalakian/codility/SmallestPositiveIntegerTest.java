package id.kalakian.codility;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

@Disabled
class SmallestPositiveIntegerTest {
  SmallestPositiveInteger smallestPositiveInteger = new SmallestPositiveInteger();

  @Test
  void shouldReturn4() {
    int[] A = new int[] {1, 2, 3};
    Assertions.assertEquals(4, smallestPositiveInteger.solution(A));
  }

  @Test
  void shouldReturn5() {
    int[] A = new int[] {1, 3, 6, 4, 1, 2};
    Assertions.assertEquals(5, smallestPositiveInteger.solution(A));
  }

  @Test
  void shouldReturn1() {
    int[] A = new int[] {-1, -3};
    Assertions.assertEquals(1, smallestPositiveInteger.solution(A));
  }
}
