"""
LeetCode 102 - Binary Tree Level Order Traversal
Category: Tree

Given the root of a binary tree, return the level order traversal of its values: left to right, one level at a time, with each level in its own list.

Examples

Input:  root = [3, 9, 20, null, null, 15, 7]
Output: [[3], [9, 20], [15, 7]]

Input:  root = [1]
Output: [[1]]

Input:  root = []
Output: []

Constraints

0 ≤ number of nodes ≤ 2000
-1000 ≤ Node.val ≤ 1000
"""
from typing import List, Optional

# Definition for TreeNode (provided by LeetCode):
class TreeNode:
     def __init__(self, val=0, left=None, right=None):
         self.val = val
         self.left = left
         self.right = right


class Solution:
    def levelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        result = []

        def traversal(node,level):
            if not node: return

            if level == len(result): result.append([])

            result[level].append(node.val)

            traversal(node.left,level+1)
            traversal(node.right,level+1)

        traversal(root,0)
        return result
