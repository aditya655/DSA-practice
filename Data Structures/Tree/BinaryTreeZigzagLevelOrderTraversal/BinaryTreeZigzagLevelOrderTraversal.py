"""
LeetCode 103 - Binary Tree Zigzag Level Order Traversal
Category: Tree

Given the root of a binary tree, return the zigzag level order traversal of its values: the first level left to right, the next level right to left, then left to right again, alternating.

Examples

Input:  root = [3, 9, 20, null, null, 15, 7]
Output: [[3], [20, 9], [15, 7]]

Input:  root = [1]
Output: [[1]]

Input:  root = []
Output: []

Constraints

0 ≤ number of nodes ≤ 2000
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
    def zigzagLevelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        pass
