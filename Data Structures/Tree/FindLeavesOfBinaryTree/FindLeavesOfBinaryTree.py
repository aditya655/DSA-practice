"""
LeetCode 366 - Find Leaves of Binary Tree
Category: Tree

Given the root of a binary tree, collect its nodes as if you were doing this:
1. Collect all the leaf nodes.
2. Remove all the leaf nodes.
3. Repeat until the tree is empty.

Return the collected groups, one list per round.

Examples

Input:  root = [1, 2, 3, 4, 5]
Output: [[4, 5, 3], [2], [1]]
# Round 1 removes leaves 4, 5, 3. Then 2 becomes a leaf. Then only 1 is left.
# [[3, 5, 4], [2], [1]] and [[3, 4, 5], [2], [1]] are also accepted (order inside a group doesn't matter).

Input:  root = [1]
Output: [[1]]

Constraints

1 ≤ number of nodes ≤ 100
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
    def findLeaves(self, root: Optional[TreeNode]) -> List[List[int]]:
        pass
