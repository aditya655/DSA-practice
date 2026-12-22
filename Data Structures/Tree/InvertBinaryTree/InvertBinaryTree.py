"""
LeetCode 226 - Invert Binary Tree
Category: Tree

Given the root of a binary tree, invert it (mirror it left-to-right, so every node's left and right children are swapped) and return its root.

Examples

Input:  root = [4, 2, 7, 1, 3, 6, 9]
Output: [4, 7, 2, 9, 6, 3, 1]

Input:  root = [2, 1, 3]
Output: [2, 3, 1]

Input:  root = []
Output: []

Constraints

0 ≤ number of nodes ≤ 100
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
    def invertTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
       if root is None:  return None;

       left = root.left;
       right = root.right;

       root.left = right;
       root.right = left;

       self.invertTree(root.left);
       self.invertTree(root.right);

       return root; 
