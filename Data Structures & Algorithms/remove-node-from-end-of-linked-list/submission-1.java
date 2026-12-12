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

 /*
 Your two-pass plan:

Count the size
Create dummy, with dummy.next = head
Starting from dummy, walk size − n steps to reach prev
prev.next = prev.next.next
Return dummy.next*/

/**
Optimised one pass solution will be using fast and slow pointer

 so we have to move fast until certain point then move both the pointer

 so we move fast until n+1, and then move both the pointer in that case slow will land on the node previous to the one which want to remove
**/

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size =0;
        ListNode curr = head;
        while(curr!=null){
            curr = curr.next;
            size ++;
        }
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode prev = dummy;

    for(int i=0; i< size-n;i++){
        prev = prev.next;
    }
    prev.next = prev.next.next;

    return dummy.next;


    }
}
//Time O(n), two passes; Space O(1)
