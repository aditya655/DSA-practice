// LeetCode 141 - Linked List Cycle
// Category: LinkedList
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given the head of a linked list, return true if the list contains a cycle: some node can be reached again by repeatedly following next pointers. Otherwise return false.

(In the examples, pos is the index of the node the tail links back to, or -1 for no cycle. pos is only used to build the test input; it is NOT passed to your function.)

Examples

Input:  head = [3, 2, 0, -4], pos = 1
Output: true          # tail connects back to the node at index 1

Input:  head = [1, 2], pos = 0
Output: true

Input:  head = [1], pos = -1
Output: false

Constraints

0 ≤ number of nodes ≤ 10⁴
-10⁵ ≤ Node.val ≤ 10⁵
pos is -1 or a valid index in the list.

Follow-up: can you solve it using O(1) memory?
*/

package LinkedList.LinkedListCycle;

import java.util.*;
import Common.ListNode;

class Solution {
    // head = [3, 2, 0, -4], pos = 1
    public boolean hasCycle(ListNode head) {
        if(head == null) return false;

        ListNode curr = head;
        ListNode fast = head.next;
        while(fast != null && fast.next != null){
            if(fast == curr) return true;
            curr = curr.next;
            fast = fast.next.next;
        }
        return false; // TODO
    }
}
