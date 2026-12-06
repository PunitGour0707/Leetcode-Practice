/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, L istNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode findkth(ListNode head,int k){
        while(head!=null&& k>1){
            head=head.next;
            k--;
        }
        return head;
    }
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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp,prev=head,front,kth,newHead;
        temp=head;
        while(temp!=null){
           kth=findkth(temp,k);
           if(kth==null){
            prev.next=temp;
            return head;
           }
           front=kth.next;
           kth.next=null;
           newHead=reverseList(temp);
           if(temp==head) head=newHead;
           else{
            prev.next=kth;
           }
           prev=temp;
           temp=front;
        }
        return head;
    
    }
}