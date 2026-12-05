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
    public ListNode reverseKGroup(ListNode head, int k) {
        
        int size = 0;
        ListNode current = head;
        while(current != null) {
            current = current.next;
            size++;
        }

        int currentIndex = 0;

        ListNode result = new ListNode();
        ListNode prevTail = result;

        current = head;
        while(currentIndex + k <= size) {
            ListNode prev = null;
            ListNode tail = current;
            for(int i = 0; i < k; i++) {
                ListNode next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }

            prevTail.next = prev;
            prevTail = tail;
            currentIndex += k;
        }

        if(currentIndex < size) {
            prevTail.next = current;
        }

        return result.next;
    }
}
