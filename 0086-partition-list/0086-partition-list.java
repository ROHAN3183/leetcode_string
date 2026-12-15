class Solution {
  public ListNode partition(ListNode head, int x) {
    if (head == null || head.next == null) {
      return head;
    }
    ListNode temp = head;

    ListNode dummyLess = new ListNode(-1);
    ListNode less = dummyLess;

    ListNode dummyMore = new ListNode(-1);
    ListNode more = dummyMore;

    while (temp != null) {

      if (temp.val < x) {
        less.next = temp;
        less = less.next;

      } else {
        more.next = temp;
        more = more.next;
      }
      temp = temp.next;

    }

    less.next = dummyMore.next;
    more.next = null;

    return dummyLess.next;
  }
}