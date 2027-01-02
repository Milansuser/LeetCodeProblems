/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode oddEvenList(ListNode head) 
    {
        // odd --> 1,3,5 , even --> 2,4
        if(head==null || head.next==null) return head;
        ListNode odd=head,even=head.next,evenHead=even;
        
        while(even!=null && even.next!=null)
        {
            odd.next=even.next;
            odd=odd.next;
            even.next=even.next.next;
            even=even.next;
        }
        odd.next=evenHead;
        return head;
    }
}