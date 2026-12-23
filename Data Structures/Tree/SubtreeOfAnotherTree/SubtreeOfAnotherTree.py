"""
LeetCode 572 - Subtree of Another Tree
Category: Tree

Given the roots of two binary trees root and subRoot, return True if root contains a subtree with exactly the same structure and values as subRoot.

A subtree of a tree is a node in that tree plus all of its descendants. The whole tree counts as a subtree of itself.

Examples

Input:  root = [3, 4, 5, 1, 2], subRoot = [4, 1, 2]
Output: True

Input:  root = [3, 4, 5, 1, 2, null, null, null, null, 0], subRoot = [4, 1, 2]
Output: False         # the 4-subtree in root also has a 0 under the 2

Constraints

1 ≤ number of nodes in root ≤ 2000
1 ≤ number of nodes in subRoot ≤ 1000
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
    def isSubtree(self, root: Optional[TreeNode], subRoot: Optional[TreeNode]) -> bool:
        if root is None and subRoot is None: return True

        if root is None or subRoot is None: return False

        if self.isSameTree(root,subRoot): return True 

        return self.isSubtree(root.left,subRoot) or self.isSubtree(root.right,subRoot)

    def isSameTree(self,root:Optional[TreeNode], subRoot:Optional[TreeNode]) -> bool:

        if root is None and subRoot is None: return True

        if root is None or subRoot is None: return False

        if root.val != subRoot.val: return False

        return self.isSameTree(root.left,subRoot.left) and self.isSameTree(root.right, subRoot.right)

    
