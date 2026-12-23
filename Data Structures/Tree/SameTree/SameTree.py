"""
LeetCode 100 - Same Tree
Category: Tree

Given the roots of two binary trees p and q, return true if they are the same: identical structure and identical values in every node.

Examples

Input:  p = [1, 2, 3], q = [1, 2, 3]
Output: true

Input:  p = [1, 2], q = [1, is None, 2]
Output: false

Input:  p = [1, 2, 1], q = [1, 1, 2]
Output: false

Constraints

0 ≤ number of nodes in each tree ≤ 100
-10⁴ ≤ Node.val ≤ 10⁴
"""
from typing import List, Optional

# Definition for TreeNode (provided by LeetCode):
class TreeNode:
     def __init__(self, val=0, left=None, right=None):
         self.val = val
         self.left = left
         self.right = right


class Solution:
    def isSameTree(self, p: Optional[TreeNode], q: Optional[TreeNode]) -> bool:
        if q  is None and p  is None: return True

        if p  is None or q  is None: return False

        if p.val != q.val:  return False 
        
        return self.isSameTree(p.left,q.left) and self.isSameTree(p.right,q.right)
