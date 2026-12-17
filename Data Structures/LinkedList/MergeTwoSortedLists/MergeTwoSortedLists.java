// LeetCode 21 - Merge Two Sorted Lists
// Category: LinkedList
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given the heads of two sorted linked lists, list1 and list2. Merge them into one sorted list by splicing together the existing nodes, and return the head of the merged list.

Examples

Input:  list1 = [1, 2, 4], list2 = [1, 3, 4]
Output: [1, 1, 2, 3, 4, 4]

Input:  list1 = [], list2 = []
Output: []

Input:  list1 = [], list2 = [0]
Output: [0]

Constraints

0 ≤ number of nodes in each list ≤ 50
-100 ≤ Node.val ≤ 100
Both lists are sorted in non-decreasing order.
*/

package LinkedList.MergeTwoSortedLists;

import java.util.*;
import Common.ListNode;

class Solution {
    // Input:  list1 = [1,2,4], list2 = [1,3,4,5,6]
    // Output: []
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode curr1 = list1, curr2 = list2;
        ListNode mergedList = null;
        ListNode tail = null;

        while(curr1 != null || curr2 != null){
            ListNode pick;

            if(curr1 == null){
                pick = curr2;
                curr2 = curr2.next;
            }

            else if(curr2 == null){
                pick = curr1;
                curr1 = curr1.next;
            }

            else{
                if(curr1.val <= curr2.val){
                    pick = curr1;
                    curr1 = curr1.next;
                }

                else{
                    pick = curr2;
                    curr2 = curr2.next;
                }
            }

            if(mergedList == null){
                mergedList = pick;
                tail = pick;
            } else{
                tail.next = pick;
                tail = pick;
            }
        }
        return mergedList; // TODO
    }
}
