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
     public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode temp=head.next;
        if(head.next.next==null){
            head.next.next=head;
            head.next=null;
            head=temp;
            return head;
        }
        temp=head;
        ListNode prev=null;;
        ListNode front=temp.next;
        while(front!=null){
            temp.next=prev;
            prev=temp;
            temp=front;
            if(temp.next!=null ){front=front.next;
            }
            if(temp.next==null) front=null;
        }
        temp.next=prev;
        return temp;
    }
    public void reorderList(ListNode head) {
        if(head==null || head.next==null ||head.next.next==null) return;
        int cnt=0;
        ListNode temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        int half=0;
        if(cnt%2==0) half=cnt/2;
        else half=(cnt/2)+1;
        temp=head;
        while(half>1){
            temp=temp.next;
            half--;
        }
        ListNode newhead=temp.next;
        temp.next=null;
        temp=head;
        newhead=reverseList(newhead);
        ListNode p1=temp;
        temp=temp.next;
        ListNode p2=newhead;
        newhead=newhead.next;
        while(temp!=null){
            p1.next=p2;
            p2.next=temp;
            p1=temp;
            temp=temp.next;
            p2=newhead;
            if(newhead!=null) newhead=newhead.next;
        }
        if(cnt%2==0){
            p1.next=p2;
        }
        return ;
    }
}