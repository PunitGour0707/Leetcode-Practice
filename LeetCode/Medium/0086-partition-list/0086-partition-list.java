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
    public ListNode partition(ListNode head, int x) {
        if(head==null || head.next==null) return head;
        ListNode d1=new ListNode(-1);
        ListNode d2=new ListNode(-1);
        ListNode t1=d1;
        ListNode t2=d2;
        ListNode cur=head;
        while(cur!=null){
            if(cur.val< x){
                t1.next=cur;
                cur=cur.next;
                t1=t1.next;
                t1.next=null;
            }
            else{
                t2.next=cur;
                cur=cur.next;
                t2=t2.next;
                t2.next=null;
            }
          
        }
          t1.next=d2.next;
            return d1.next;
    }
}