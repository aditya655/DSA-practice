"""
LeetCode 104 - Maximum Depth of Binary Tree
Category: Tree

Given the root of a binary tree, return its maximum depth: the number of nodes on the longest path from the root down to a leaf.

(Trees in the examples are written in level order, with null for a missing child.)

Examples

Input:  root = [3, 9, 20, null, null, 15, 7]
Output: 3

Input:  root = [1, null, 2]
Output: 2

Constraints

0 ≤ number of nodes ≤ 10⁴
-100 ≤ Node.val ≤ 100
"""
from typing import List, Optional

# Definition for TreeNode (provided by LeetCode):
class TreeNode:
     def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right


class Solution:
    def maxDepth(self, root: Optional[TreeNode]) -> int:
        if root is None: return 0

        return max( self.maxDepth(root.left),self.maxDepth(root.right)) + 1
    
