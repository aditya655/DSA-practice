"""
LeetCode 543 - Diameter of Binary Tree
Category: Tree

Given the root of a binary tree, return the length of its diameter: the longest path between any two nodes, measured in edges. The path may or may not pass through the root.

Examples

Input:  root = [1, 2, 3, 4, 5]
Output: 3             # path 4 -> 2 -> 1 -> 3 or 5 -> 2 -> 1 -> 3

Input:  root = [1, 2]
Output: 1

Constraints

1 ≤ number of nodes ≤ 10⁴
-100 ≤ Node.val ≤ 100
"""
from typing import List, Optional

# Definition for TreeNode (provided by LeetCode):
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        pass
