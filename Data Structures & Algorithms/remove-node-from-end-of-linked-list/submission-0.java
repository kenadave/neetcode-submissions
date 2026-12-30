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
    public ListNode removeNthFromEnd(ListNode head, int n) {
            ListNode res = new ListNode(0,head);
            ListNode curr = res;
            int count=0;
            while(curr!=null){
                count++;
                curr=curr.next;
            }
            n=count-n;
            count=0;
            curr=res;
            while(curr!=null){
                count++;
                if(count==n){
                    curr.next=curr.next.next;
                    break;
                }
                curr=curr.next;
            }
            return res.next;
    }
}
