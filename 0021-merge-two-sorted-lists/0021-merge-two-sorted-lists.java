class Solution {
  public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    ListNode dummy = new ListNode(-1);
    ListNode temp = dummy;
    while (list1 != null && list2 != null) {
      if (list1.val > list2.val) {
        ListNode next = list2.next;
        temp.next = list2;
        list2 = next;
      } else if (list1.val <= list2.val) {
        ListNode next = list1.next;
        temp.next = list1;

        list1 = next;
      }
      temp = temp.next;
    }
    if (list1 != null) {
      temp.next = list1;

    }
    if (list2 != null) {
      temp.next = list2;
    }
    return dummy.next;
  }
}