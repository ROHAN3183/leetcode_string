class Solution {
  public ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode temp = head;
    int size = 0;
    while (temp != null) {
      size++;
      temp = temp.next;
    }
    if (n % size == 0) {
      return head.next;
    }
    ListNode curr = head;
    for (int i = 0; i < size - n; i++) {
      if (i == size - n - 1) {
        curr.next = curr.next.next;
        break;
      }
      curr = curr.next;
    }
    return head;

  }
}