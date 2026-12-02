"""
LeetCode 98 - Validate Binary Search Tree
Category: Tree

Given the root of a binary tree, determine whether it is a valid binary search tree (BST).

A valid BST means:
- Every node in a node's left subtree has a value strictly less than the node's value.
- Every node in a node's right subtree has a value strictly greater than the node's value.
- Both the left and right subtrees are also valid BSTs.

Examples

Input:  root = [2, 1, 3]
Output: true

Input:  root = [5, 1, 4, null, null, 3, 6]
Output: false         # 4 is in the root's right subtree but is less than 5

Constraints

1 ≤ number of nodes ≤ 10⁴
-2³¹ ≤ Node.val ≤ 2³¹ - 1
"""
from typing import List, Optional

# Definition for TreeNode (provided by LeetCode):
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution:
    def isValidBST(self, root: Optional[TreeNode]) -> bool:
        pass
