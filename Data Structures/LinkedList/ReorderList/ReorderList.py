"""
LeetCode 143 - Reorder List
Category: LinkedList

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
"""
from typing import List, Optional

# Definition for ListNode (provided by LeetCode):
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next


class Solution:
    def reorderList(self, head: Optional[ListNode]) -> None:
        pass
