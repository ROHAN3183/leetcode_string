class Solution {
  public ListNode rotateRight(ListNode head, int k) {

    if (head == null || head.next == null) {
      return head;
    }

    ListNode temp = head;
    int n = 0;
    ListNode prev = null;

    while (temp != null) {
      n++;
      prev = temp;
      temp = temp.next;
    }
    k = k % n;
    if (k <= 0) {
      return head;
    }
    int pos = n - k;
    temp = head;
    ListNode prev2 = null;
    for (int i = 0; i < pos; i++) {
      prev2 = temp;
      temp = temp.next;
    }
    prev.next = head;
    prev2.next = null;

    return temp;
  }
}