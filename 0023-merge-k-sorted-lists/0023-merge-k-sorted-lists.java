class Solution {
  public ListNode mergeKLists(ListNode[] lists) {
    PriorityQueue<ListNode> pq = new PriorityQueue<>(
        (a, b) -> Integer.compare(a.val, b.val));

    for (int i = 0; i < lists.length; i++) {
      if (lists[i] != null) {
        pq.add(lists[i]);
      }
    }
    ListNode dummy = new ListNode(-1);
    ListNode temp = dummy;

    while (!pq.isEmpty()) {
      ListNode curr = pq.poll();
      temp.next = curr;
      temp = temp.next;
      if (curr.next != null) {
        pq.add(curr.next);
      }
    }
    return dummy.next;
  }
}