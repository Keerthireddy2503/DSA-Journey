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
    public ListNode removeElements(ListNode head, int val) {
        if(head==null) return head;
        while(head!=null && head.val==val){
            head = head.next;
        }
        ListNode temp = head;
        ListNode prev = null;
        for(temp=head;temp!=null;temp=temp.next){
            if(temp.val==val){
                prev.next = temp.next;
            }
            else{
                prev = temp;
            }
        }
        return head;
    }
}