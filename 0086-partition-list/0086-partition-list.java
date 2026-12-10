class Solution {
    public ListNode partition(ListNode head, int x) {
        if (head == null || head.next == null) {
            return head;
        }
        ArrayList<Integer> less = new ArrayList<>();
        ArrayList<Integer> more = new ArrayList<>();
        ListNode temp = head;

        while (temp != null) {
            if (temp.val < x) {
                less.add(temp.val);
            } else if (temp.val >= x) {
                more.add(temp.val);
            }
            temp = temp.next;
        }

        int i = 0;
        int j = 0;

        temp = head;

        while (i < less.size()) {
            temp.val = less.get(i++);
            temp = temp.next;
        }

        while (j < more.size()) {
            temp.val = more.get(j++);
            temp = temp.next;
        }
        return head;
    }
}