"""
LeetCode 110 - Balanced Binary Tree
Category: Tree

Given a binary tree, determine whether it is height-balanced.

A height-balanced tree is one where, for every node, the heights of the left and right subtrees differ by at most 1.

Examples

Input:  root = [3, 9, 20, null, null, 15, 7]
Output: true

Input:  root = [1, 2, 2, 3, 3, null, null, 4, 4]
Output: false

Input:  root = []
Output: true

Constraints

0 ≤ number of nodes ≤ 5000
-10⁴ ≤ Node.val ≤ 10⁴
"""
from typing import List, Optional

# Definition for TreeNode (provided by LeetCode):
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution:
    def isBalanced(self, root: Optional[TreeNode]) -> bool:
        if root is None: return True

        left = self.height(root.left)
        right = self.height(root.right)

        diff = abs(left-right)

        return diff <= 1 and self.isBalanced(root.left) and self.isBalanced(root.right)

    def height(self, node:Optional[TreeNode]) -> int:
        if node is None: return 0

        return max(self.height(node.right),self.height(node.left)) + 1

