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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode start = new ListNode();
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        if (list1.val <= list2.val) {
            start.val = list1.val;
            list1 = list1.next;
        } else {
            start.val = list2.val;
            list2 = list2.next;
        }
        ListNode current = new ListNode();
        ListNode prev = null;
        start.next = current;
        while (true) {
            if (list1 == null && list2 == null) {
                break;
            }
            if (list1 != null && (list2 == null || list1.val <= list2.val)) {
                current.val = list1.val;
                list1 = list1.next;
                current.next = new ListNode();
                prev = current;
                current = current.next;
            } else {
                current.val = list2.val;
                list2 = list2.next;
                current.next = new ListNode();
                prev = current;
                current = current.next;
            }
        }
        if (prev != null) {
            prev.next = null;
        }
        return start;
    }
}