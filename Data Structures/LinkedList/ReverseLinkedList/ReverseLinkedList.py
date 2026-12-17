"""
LeetCode 206 - Reverse Linked List
Category: LinkedList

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
"""
from typing import List, Optional

# Definition for ListNode (provided by LeetCode):
class ListNode:
     def __init__(self, val=0, next=None):
         self.val = val
         self.next = next


class Solution:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        curr = head
        prev = None
        while curr:
           temp = curr.next
           curr.next = prev
           prev = curr
           curr = temp
        return prev 
