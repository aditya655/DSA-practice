"""
LeetCode 124 - Binary Tree Maximum Path Sum
Category: Tree

A path in a binary tree is a sequence of nodes where each pair of neighboring nodes is joined by an edge. A node can appear in the path at most once. The path doesn't have to pass through the root.

The path sum is the sum of the node values on the path.

Given the root of a binary tree, return the maximum path sum of any non-empty path.

Examples

Input:  root = [1, 2, 3]
Output: 6             # path 2 -> 1 -> 3

Input:  root = [-10, 9, 20, null, null, 15, 7]
Output: 42            # path 15 -> 20 -> 7

Constraints

1 ≤ number of nodes ≤ 3 * 10⁴
-1000 ≤ Node.val ≤ 1000
"""
from typing import List, Optional

# Definition for TreeNode (provided by LeetCode):
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution:
    def maxPathSum(self, root: Optional[TreeNode]) -> int:
        pass
