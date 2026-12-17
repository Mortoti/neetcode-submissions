class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next; // store next node
            curr.next = prev;          // reverse the link
            prev = curr;               // advance prev
            curr = next;               // advance curr
        }

        return prev;                   // prev is the new head
    }
}