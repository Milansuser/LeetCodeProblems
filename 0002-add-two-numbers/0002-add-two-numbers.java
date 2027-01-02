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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry=0,total=0;
        ListNode dummy=new ListNode();
        ListNode result=dummy; // new ListNode();

        while(l1!=null || l2!=null || carry!=0)
        {
            total=carry;

            if(l1!=null)
            {
                total=total+l1.val;
                l1=l1.next;
            }

            if(l2!=null)
            {
                total=total+l2.val;
                l2=l2.next;
            }

            // 15 --> carry=1 == / 10 , --> 5 output == LastDigit == % 10
            int number=total%10; // --> LastDigit
            carry=total/10; // --> carry
            dummy.next=new ListNode(number);
            dummy=dummy.next;
        }

        return result.next;
    }
}