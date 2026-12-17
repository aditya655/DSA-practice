// LeetCode 206 - Reverse Linked List
// Category: LinkedList
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given the head of a singly linked list, reverse the list and return the new head.

Examples

Input:  head = [1, 2, 3, 4, 5]
Output: [5, 4, 3, 2, 1]

Input:  head = [1, 2]
Output: [2, 1]

Input:  head = []
Output: []

Constraints

0 ≤ number of nodes ≤ 5000
-5000 ≤ Node.val ≤ 5000

Follow-up: can you do it both iteratively and recursively?
*/

package LinkedList.ReverseLinkedList;

import java.util.*;
import Common.ListNode;

class Solution {
    public ListNode reverseList(ListNode head) { 
        ListNode curr = head;
        ListNode prev = null;
        while(curr != null){
           ListNode temp = curr.next;
           curr.next = prev;
           prev = curr;
           curr = temp;
        }
        return prev; 
    }
}
