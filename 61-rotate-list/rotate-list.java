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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null || k==0) return head;
        ListNode temp = head;
        ListNode curr = head;
        int n = 1;
        while(temp.next!=null){
            temp = temp.next;
            n++;
        }
        k = k%n;
        ListNode prev = null;
        if(k==0) return head;
        while(k-->0){
            for(int i=0;i<n-1;i++){
                prev=curr;
                curr=curr.next;
            }
            prev.next=null;
            curr.next=head;
            head=curr;
        }
        return head;
    }
}