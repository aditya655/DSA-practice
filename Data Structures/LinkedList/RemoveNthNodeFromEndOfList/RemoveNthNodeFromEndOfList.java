// LeetCode 19 - Remove Nth Node From End of List
// Category: LinkedList
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given the head of a linked list, remove the nth node counting from the end of the list, and return the head.

Examples

Input:  head = [1, 2, 3, 4, 5], n = 2
Output: [1, 2, 3, 5]

Input:  head = [1], n = 1
Output: []

Input:  head = [1, 2], n = 1
Output: [1]

Constraints

1 ≤ sz ≤ 30, where sz is the number of nodes
0 ≤ Node.val ≤ 100
1 ≤ n ≤ sz

Follow-up: can you do it in one pass?
*/

package LinkedList.RemoveNthNodeFromEndOfList;

import java.util.*;
import Common.ListNode;

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0,head);
        ListNode slow = dummy, fast = dummy;

        for(int i = 0; i < n; i++) fast = fast.next;

        while (fast != null){
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;
        return dummy.next;

    }
}
