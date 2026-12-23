"""
LeetCode 235 - Lowest Common Ancestor of a Binary Search Tree
Category: Tree

Given a binary search tree (BST) and two of its nodes p and q, return their lowest common ancestor (LCA).

The LCA is the lowest (deepest) node that has both p and q as descendants. A node counts as a descendant of itself.

Examples

Input:  root = [6, 2, 8, 0, 4, 7, 9, null, null, 3, 5], p = 2, q = 8
Output: 6

Input:  root = [6, 2, 8, 0, 4, 7, 9, null, null, 3, 5], p = 2, q = 4
Output: 2             # a node can be its own ancestor

Input:  root = [2, 1], p = 2, q = 1
Output: 2

Constraints

2 ≤ number of nodes ≤ 10⁵
-10⁹ ≤ Node.val ≤ 10⁹
All Node.val values are unique.
p != q
p and q both exist in the BST.
"""
from typing import List, Optional

# Definition for TreeNode (provided by LeetCode):
class TreeNode:
     def __init__(self, val=0, left=None, right=None):
         self.val = val
         self.left = left
         self.right = right


class Solution:
    def lowestCommonAncestor(self, root: Optional[TreeNode], p: Optional[TreeNode], q: Optional[TreeNode]) -> Optional[TreeNode]:
        if p.val < root.val and q.val < root.val: return self.lowestCommonAncestor(root.left, p, q)

        if p.val > root.val and q.val > root.val: return self.lowestCommonAncestor(root.right, p, q)

        return root
