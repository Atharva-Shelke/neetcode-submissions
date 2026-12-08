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
        if(head==null){
            return head;
        }

        ListNode last = head;
        int n=1;
        while(last.next!=null){
            last=last.next;
            n++;
        }
        last.next=head;

        ListNode newLast = head;

        k%=n;

        for(int i=1;i<n-k;i++){
            newLast=newLast.next;
        }

        head=newLast.next;
        newLast.next=null;

        return head;
    }
}