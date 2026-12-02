"""
LeetCode 876 - Middle of the Linked List
Category: LinkedList

Given the head of a singly linked list, return the middle node. If there are two middle nodes (even length), return the second one.

Examples

Input:  head = [1, 2, 3, 4, 5]
Output: [3, 4, 5]     # node 3 is the middle

Input:  head = [1, 2, 3, 4, 5, 6]
Output: [4, 5, 6]     # two middles (3 and 4); return the second

Constraints

1 ≤ number of nodes ≤ 100
1 ≤ Node.val ≤ 100
"""
from typing import List, Optional

# Definition for ListNode (provided by LeetCode):
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next


class Solution:
    def middleNode(self, head: Optional[ListNode]) -> Optional[ListNode]:
        pass
