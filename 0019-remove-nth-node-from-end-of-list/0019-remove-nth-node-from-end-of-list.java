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
        if(head.next==null && n==1) return null;
        else if(head.next==null) return head;
        int cnt=0;
        ListNode temp=head;
        ListNode cur=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        if(cnt==n) return head.next;
        int f=cnt-n;
        for(int i=1;i<f;i++){
            cur=cur.next;
        }
        if(cur.next!=null)cur.next=cur.next.next;
        else cur.next=null;
        return head;
    }
}