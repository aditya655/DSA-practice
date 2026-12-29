"""
LeetCode 199 - Binary Tree Right Side View
Category: Tree

Given the root of a binary tree, imagine standing on its right side. Return the values of the nodes you can see, ordered from top to bottom.

Examples

Input:  root = [1, 2, 3, null, 5, null, 4]
Output: [1, 3, 4]

Input:  root = [1, 2, 3, 4, null, null, null, 5]
Output: [1, 3, 4, 5]  # the deep left node 5 is visible because nothing is to its right

Input:  root = [1, null, 3]
Output: [1, 3]

Input:  root = []
Output: []

Constraints

0 ≤ number of nodes ≤ 100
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
    def rightSideView(self, root: Optional[TreeNode]) -> List[int]:
        right = []
        self.traverse(root,0,right)
        return right

    def traverse(self,node:Optional[TreeNode], depth:int, rightSide:[]) -> None:
        if node is None: return

        if depth == len(rightSide): rightSide.append(node.val)

        self.traverse(node.right, depth+1, rightSide)
        self.traverse(node.left, depth+1, rightSide)

