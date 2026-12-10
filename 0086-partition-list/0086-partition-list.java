class Solution {
    public ListNode partition(ListNode head, int x) {
        
        if (head == null || head.next == null) {
            return head;
        }

        ListNode dummyLess = new ListNode(-1);
        ListNode dummyMore = new ListNode(-1);

        ListNode Less = dummyLess;
        ListNode more = dummyMore;
        ListNode temp = head;
        while (temp != null) {
            if (temp.val < x) {
                Less.next = temp;
                Less = temp;
            } else {
                more.next = temp;
                more = temp;
            }
            temp = temp.next;
        }
        Less.next = dummyMore.next;
        more.next = null;
        return dummyLess.next;
    }
}