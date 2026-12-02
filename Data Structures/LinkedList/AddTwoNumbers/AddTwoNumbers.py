"""
LeetCode 2 - Add Two Numbers
Category: LinkedList

You're given two non-empty linked lists that represent two non-negative integers. The digits are stored in reverse order (the head is the ones digit), one digit per node. Add the two numbers and return the sum as a linked list in the same reverse-digit format.

Neither number has leading zeros, except the number 0 itself.

Examples

Input:  l1 = [2, 4, 3], l2 = [5, 6, 4]
Output: [7, 0, 8]     # 342 + 465 = 807

Input:  l1 = [0], l2 = [0]
Output: [0]

Input:  l1 = [9, 9, 9, 9, 9, 9, 9], l2 = [9, 9, 9, 9]
Output: [8, 9, 9, 9, 0, 0, 0, 1]

Constraints

1 ≤ number of nodes in each list ≤ 100
0 ≤ Node.val ≤ 9
The lists represent numbers without leading zeros.
"""
from typing import List, Optional

# Definition for ListNode (provided by LeetCode):
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next


class Solution:
    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode]) -> Optional[ListNode]:
        pass
