class ListNode 
{
  int val;
  ListNode next;
  ListNode(int v) 
  { 
    val = v; 
  }
  ListNode(int v, ListNode n) 
  { 
    val = v; 
    next = n; 
  }
}

class Solution 
{
  public ListNode partition(ListNode head, int x) 
  {
    ListNode beforeHead = new ListNode(0);
    ListNode afterHead = new ListNode(0);
    ListNode before = beforeHead;
    ListNode after = afterHead;
    while (head != null) 
    {
      if (head.val < x) 
      {
        before.next = head;
        before = before.next;
      } 
      else 
      {
        after.next = head;
        after = after.next;
      }
      head = head.next;
    }
    after.next = null;
    before.next = afterHead.next;
    return beforeHead.next;
  }
  public void printList(ListNode head) 
  {
    System.out.print("[");
    ListNode current = head;
    while (current != null) 
    {
      System.out.print(current.val);
      if (current.next != null) 
        System.out.print(",");
      current = current.next;
    }
    System.out.println("]");
  }
  public static void main(String args[]) 
  {
    Solution sol = new Solution();
    ListNode head1 = new ListNode(1, new ListNode(4, new ListNode(3, new ListNode(2, new ListNode(5, new ListNode(2))))));
    ListNode result1 = sol.partition(head1, 3);
    System.out.print("Example 1 Output: ");
    sol.printList(result1);

    ListNode head2 = new ListNode(2, new ListNode(1));
    ListNode result2 = sol.partition(head2, 2);
    System.out.print("Example 2 Output: ");
    sol.printList(result2);
  }
}
