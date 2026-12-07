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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null) return null;
        ListNode f = head.next;
        ListNode s = head;

        while(f!=null) {
            if(f.val != s.val) {
                s = s.next;
                s.val = f.val;
            }
            f= f.next;
        }
        s.next = null;
        return head;
    }
}