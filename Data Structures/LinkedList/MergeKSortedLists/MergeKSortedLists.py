"""
LeetCode 23 - Merge K Sorted Lists
Category: LinkedList

You're given an array of k linked lists, each sorted in ascending order. Merge all of them into one sorted linked list and return its head.

Examples

Input:  lists = [[1, 4, 5], [1, 3, 4], [2, 6]]
Output: [1, 1, 2, 3, 4, 4, 5, 6]

Input:  lists = []
Output: []

Input:  lists = [[]]
Output: []

Constraints

0 ≤ k ≤ 10⁴
0 ≤ length of lists[i] ≤ 500
-10⁴ ≤ lists[i][j] ≤ 10⁴
Each lists[i] is sorted in ascending order.
The total number of nodes is at most 10⁴.
"""
from typing import List, Optional

# Definition for ListNode (provided by LeetCode):
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next


class Solution:
    def mergeKLists(self, lists: List[Optional[ListNode]]) -> Optional[ListNode]:
        pass
