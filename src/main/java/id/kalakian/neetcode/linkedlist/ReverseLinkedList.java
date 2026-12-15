package id.kalakian.neetcode.linkedlist;

// https://neetcode.io/problems/reverse-a-linked-list/question?list=neetcode150
class ReverseLinkedList {

  // the idea is to have two pointers of current and previous
  ListNode reverseList(ListNode head) {
    ListNode curr = head;
    ListNode prev = null;
    while (curr != null) {
      ListNode next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
    }
    return prev;
  }

  String toString(ListNode head) {
    ListNode current = head;
    StringBuilder sb = new StringBuilder();
    sb.append("[");
    while (current != null) {
      sb.append(current.toString());
      if (current.next != null) {
        sb.append(',');
      }
      current = current.next;
    }
    sb.append("]");
    return sb.toString();
  }

  static class ListNode {
    int val;
    ListNode next;

    ListNode() {}

    ListNode(int val) {
      this.val = val;
    }

    ListNode(int val, ListNode next) {
      this.val = val;
      this.next = next;
    }

    @Override
    public String toString() {
      return String.valueOf(val);
    }
  }
}
