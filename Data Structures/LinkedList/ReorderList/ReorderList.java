// LeetCode 143 - Reorder List
// Category: LinkedList
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given the head of a singly linked list L0 → L1 → ... → Ln-1 → Ln.

Reorder it to: L0 → Ln → L1 → Ln-1 → L2 → Ln-2 → ...

You must rearrange the nodes themselves, not just change their values. Modify the list in place; don't return anything.

Examples

Input:  head = [1, 2, 3, 4]
Output: [1, 4, 2, 3]

Input:  head = [1, 2, 3, 4, 5]
Output: [1, 5, 2, 4, 3]

Constraints

1 ≤ number of nodes ≤ 5 * 10⁴
1 ≤ Node.val ≤ 1000
*/

package LinkedList.ReorderList;

import java.util.*;
import Common.ListNode;

class Solution {
    public void reorderList(ListNode head) {
        if(head.next == null || head.next.next == null) return;

        ListNode slow = head, fast = head;
        while (fast.next != null & fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode second = slow.next;
        slow.next = null;

        ListNode prev = null;
        while (second != null) {
            ListNode next = second.next;
            second.next = prev;
            prev = second;
            second = next;
        }
        second = prev;

        ListNode first = head;
        while(second != null){
            ListNode firstNext = first.next;
            ListNode secondNext = second.next;

            first.next = second;
            second.next = firstNext;

            first = firstNext;
            second = secondNext;
        }
    }
}
