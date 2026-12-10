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
    public void reorderList(ListNode head) {
        /*
        Find the middle with slow and fast pointers
        Cut: second = slow.next, then slow.next = null
        Reverse the second half
        Weave: save both nexts, link, move on, repeat while second != null
        */

        ListNode slow = head, fast = head;

        while(fast.next != null && fast.next.next !=null){
            fast = fast.next.next;
            slow = slow.next;
        }
        //cut
        ListNode second = slow.next;
        slow.next = null;

        // reverse
        second = reverse(second);

        //weave
        ListNode first = head;

        while(second != null){
            ListNode temp1 = first.next;
            ListNode temp2 = second.next;

            first.next = second;
            second.next= temp1;

            first = temp1 ;
            second = temp2;


        }



    }
    private ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;

        while(curr !=null){
            ListNode temp = curr.next; // save next
            curr.next = prev; // filp the link
            prev = curr;// move previous forward
            curr = temp; // move curr forward
        }
        return prev; // new head

    }
}
