"""
LeetCode 21 - Merge Two Sorted Lists
Category: LinkedList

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
"""
from typing import List, Optional

# Definition for ListNode (provided by LeetCode):
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next


class Solution:
    def mergeTwoLists(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:
         curr1, curr2 = list1, list2
         merged_list = None
         tail = None

         while curr1 or curr2:
           pick = None
           if curr1 is None: 
                pick = curr2
                curr2 = curr2.next
           elif curr2 is None:
                pick = curr1
                curr1 = curr1.next
           else:
                if curr1.val <= curr2.val:
                    pick = curr1
                    curr1 = curr1.next
                else:
                    pick = curr2
                    curr2 = curr2.next
           if merged_list is None:
                merged_list = pick
                tail = pick
           else:
                tail.next = pick
                tail = pick
         return merged_list 
