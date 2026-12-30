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
        int sum=0;
        int carry=0;
        int digit1=0;
        int digit2=0;
        ListNode l3=new ListNode();
        ListNode dummy=l3;
        while(l1!=null || l2!=null){
            if(l1==null){
                digit1=0;
            }else{
                digit1=l1.val;
                l1=l1.next;
            }
            if(l2==null){
                digit2=0;
            }else{
                digit2=l2.val;
                l2=l2.next;
            }
            int digit3=digit1+digit2+carry;
            if(digit3>=10){
                carry=digit3/10;
                digit3=digit3%10;
                //System.out.println("carryhh"+digit3);
            }else{
                carry=0;
                //System.out.println("carryzero"+digit3);
            }
            //System.out.println(digit3);
            l3.next=new ListNode(digit3);
            l3=l3.next;
            //System.out.println("carryhere111"+carry);
        }
        //System.out.println("carryhere"+carry);
        if(carry>0){
            //System.out.println("carry");
            l3.next=new ListNode(carry);
        }
        return dummy.next;
    }
}
