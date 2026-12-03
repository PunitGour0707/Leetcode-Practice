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
    public ListNode mergeKLists(ListNode[] arr) {
        int n=arr.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i=0;i<n;i++){
            ListNode cur=arr[i];
            while(cur!=null){
                pq.add(cur.val);
                cur=cur.next;
            }
        }
        if(pq.isEmpty()) return null;
        ListNode head=new ListNode(pq.poll());
        ListNode temp=head;
        while(!pq.isEmpty()){
            ListNode x=new ListNode(pq.poll());
            temp.next=x;
            temp=temp.next;
        }
        return head;

    }
}