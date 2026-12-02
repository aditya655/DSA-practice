"""
LeetCode 114 - Flatten Binary Tree to Linked List
Category: Tree

Given the root of a binary tree, flatten it into a "linked list" in place:
- Use the same TreeNode objects. Each node's right pointer points to the next node in the list, and every left pointer is null.
- The list must be in the same order as a pre-order traversal of the tree (node, left subtree, right subtree).

Examples

Input:  root = [1, 2, 5, 3, 4, null, 6]
Output: [1, null, 2, null, 3, null, 4, null, 5, null, 6]

Input:  root = []
Output: []

Input:  root = [0]
Output: [0]

Constraints

0 ≤ number of nodes ≤ 2000
-100 ≤ Node.val ≤ 100

Follow-up: can you flatten it in place with O(1) extra space?
"""
from typing import List, Optional

# Definition for TreeNode (provided by LeetCode):
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution:
    def flatten(self, root: Optional[TreeNode]) -> None:
        pass
