package id.kalakian.neetcode.linkedlist;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ReverseLinkedListTest {
  ReverseLinkedList reverseLinkedList = new ReverseLinkedList();

  @Test
  void shouldReturnEmptyString() {
    ReverseLinkedList.ListNode head = null;

    Assertions.assertEquals("[]", reverseLinkedList.toString(head));
  }

  @Test
  void shouldReturnString() {
    ReverseLinkedList.ListNode head =
        new ReverseLinkedList.ListNode(
            0,
            new ReverseLinkedList.ListNode(
                1, new ReverseLinkedList.ListNode(2, new ReverseLinkedList.ListNode(3))));

    Assertions.assertEquals("[0,1,2,3]", reverseLinkedList.toString(head));
  }

  @Test
  void reverseShouldReturnEmpty() {
    ReverseLinkedList.ListNode head = null;
    ReverseLinkedList.ListNode reverse = reverseLinkedList.reverseList(head);

    Assertions.assertEquals("[]", reverseLinkedList.toString(reverse));
  }

  @Test
  void reverseShouldReturnReversedList() {
    ReverseLinkedList.ListNode head =
        new ReverseLinkedList.ListNode(
            0,
            new ReverseLinkedList.ListNode(
                1, new ReverseLinkedList.ListNode(2, new ReverseLinkedList.ListNode(3))));

    ReverseLinkedList.ListNode reverse = reverseLinkedList.reverseList(head);

    Assertions.assertEquals("[3,2,1,0]", reverseLinkedList.toString(reverse));
  }
}
