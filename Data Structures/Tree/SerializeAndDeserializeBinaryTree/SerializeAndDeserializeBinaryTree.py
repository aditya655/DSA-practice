"""
LeetCode 297 - Serialize and Deserialize Binary Tree
Category: Tree

Serialization turns a data structure into a string so it can be stored or sent somewhere, then rebuilt later.

Design an algorithm to serialize a binary tree into a string and deserialize that string back into the exact same tree. How you format the string is up to you; the only requirement is that deserialize(serialize(root)) gives back an identical tree.

Implement the Codec class:
- String serialize(TreeNode root): encodes a tree to a single string.
- TreeNode deserialize(String data): decodes the string back into the tree.

Examples

Input:  root = [1, 2, 3, null, null, 4, 5]
Output: [1, 2, 3, null, null, 4, 5]

Input:  root = []
Output: []

Constraints

0 ≤ number of nodes ≤ 10⁴
-1000 ≤ Node.val ≤ 1000
"""
from typing import List, Optional

# Definition for TreeNode (provided by LeetCode):
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Codec:
    def __init__(self):
        pass

    def serialize(self, root: Optional[TreeNode]) -> str:
        pass

    def deserialize(self, data: str) -> Optional[TreeNode]:
        pass
