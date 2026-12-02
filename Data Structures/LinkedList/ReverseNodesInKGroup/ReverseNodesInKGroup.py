"""
LeetCode 25 - Reverse Nodes in k-Group
Category: LinkedList

Given the head of a linked list, reverse the nodes k at a time and return the modified list.

k is a positive integer no larger than the list length. If the number of nodes isn't a multiple of k, the leftover nodes at the end stay in their original order.
You may only change the links between nodes, not the values inside them.

Examples

Input:  head = [1, 2, 3, 4, 5], k = 2
Output: [2, 1, 4, 3, 5]

Input:  head = [1, 2, 3, 4, 5], k = 3
Output: [3, 2, 1, 4, 5]

Constraints

1 ≤ k ≤ n ≤ 5000, where n is the number of nodes
0 ≤ Node.val ≤ 1000

Follow-up: can you do it using O(1) extra memory?
"""
from typing import List, Optional

# Definition for ListNode (provided by LeetCode):
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next


class Solution:
    def reverseKGroup(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        pass
