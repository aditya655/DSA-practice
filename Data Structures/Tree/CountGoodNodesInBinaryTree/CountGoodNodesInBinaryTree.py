"""
LeetCode 1448 - Count Good Nodes in Binary Tree
Category: Tree

Given a binary tree root, a node X is "good" if no node on the path from the root to X has a value greater than X.

Return the number of good nodes in the tree.

Examples

Input:  root = [3, 1, 4, 3, null, 1, 5]
Output: 4
# Good nodes: the root 3, the 4, the 5, and the 3 under the 1 (path 3 -> 1 -> 3).

Input:  root = [3, 3, null, 4, 2]
Output: 3             # the 2 is not good because 3 is above it

Input:  root = [1]
Output: 1

Constraints

1 ≤ number of nodes ≤ 10⁵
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
    def goodNodes(self, root: Optional[TreeNode]) -> int:
       def dfs(node,max_val):
           if not node: return 0

           good_nodes = 0
           if node.val >= max_val: good_nodes += 1

           max_val = max(node.val,max_val)

           good_nodes += dfs(node.left,max_val)
           good_nodes += dfs(node.right,max_val)

           return good_nodes
       return dfs(root,float('-inf'))
