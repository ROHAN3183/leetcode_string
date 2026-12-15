class Solution {
  public ListNode mergeKLists(ListNode[] lists) {
    ArrayList<Integer> list = new ArrayList<>();

    for (int i = 0; i < lists.length; i++) {
      ListNode curr=lists[i];
      while(curr!=null){
        list.add(curr.val);
        curr=curr.next;
      }
    }
    Collections.sort(list);
    ListNode dummy = new ListNode(-1);
    ListNode temp = dummy;

    for (int i = 0; i < list.size(); i++) {
      temp.next= new ListNode(list.get(i));
      temp = temp.next;
    }
    return dummy.next;
  }
}