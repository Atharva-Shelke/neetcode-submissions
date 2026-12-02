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
    public ListNode reverseBetween(ListNode head, int left, int right) {

        if(head==null || left==right){
            return head;
        }
        
        ListNode h = head;
        ListNode before = null;
        int pos = 1;
        while(h!=null && pos<left){
            before=h;
            pos++;
            h=h.next;
        }

        int times = right-left+1;
        ListNode curr = h;
        ListNode prev = null;
        while(times>0){
            ListNode nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
            times--;
        }
    
        h.next = curr;
        if(before!=null){
            before.next=prev;
            return head;
        }
        return prev;
    }
}