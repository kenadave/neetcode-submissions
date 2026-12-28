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
    public boolean hasCycle(ListNode head) {
        ListNode pointerA=head;
        ListNode pointerB=head;
        while(pointerB!=null && pointerB.next!=null){
            pointerA = pointerA.next;
            pointerB = pointerB.next.next;
            if(pointerA==pointerB){
                return true;
            }
        }
        return false;
    }
}
