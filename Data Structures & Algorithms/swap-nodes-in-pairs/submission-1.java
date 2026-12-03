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
    public ListNode swapPairs(ListNode head) {
        if(head==null){
            return head;
        }

        ListNode left=head;
        ListNode right=null;
        int size=2;
        ListNode prevLeft=null;
        ListNode res=null;

        while(true){
            right=left;
            for(int i=0;i<(size-1);i++){
                if(right==null){
                    break;
                }
                right=right.next;
            }
            if(right!=null){
                ListNode nextLeft=right.next;
                reverse(left,size);
                if(prevLeft!=null){
                    prevLeft.next=right;
                }
                prevLeft=left;
                if(res==null){
                    res=right;
                }

                left=nextLeft;
            }
            else{
                if(prevLeft != null){
                    prevLeft.next=left;
                }
                if(res==null){
                    res=left;
                }
                
                break;
            }
        }
        return res;
    }

    static void reverse(ListNode left,int size){
        ListNode curr = left;
        ListNode prev = null;
        for(int i=0;i<size;i++){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
    }
}
