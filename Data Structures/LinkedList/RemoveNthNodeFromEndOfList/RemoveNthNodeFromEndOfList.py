"""
LeetCode 19 - Remove Nth Node From End of List
Category: LinkedList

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
"""
from typing import List, Optional

# Definition for ListNode (provided by LeetCode):
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next


class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        pass
