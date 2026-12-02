"""
LeetCode 133 - Clone Graph
Category: Graph

Given a reference to one node in a connected undirected graph, return a deep copy (clone) of the whole graph.

Each node has an integer val and a list of its neighbors.

(For testing, node i has val = i, numbering starts at 1, and the graph is shown as an adjacency list: list i holds the neighbors of node i. You're given the node with val = 1. If the graph is empty you get null.)

Examples

Input:  adjList = [[2, 4], [1, 3], [2, 4], [1, 3]]
Output: [[2, 4], [1, 3], [2, 4], [1, 3]]
# Node 1's neighbors are 2 and 4, node 2's are 1 and 3, and so on.

Input:  adjList = [[]]
Output: [[]]          # one node with no neighbors

Input:  adjList = []
Output: []            # empty graph

Constraints

0 ≤ number of nodes ≤ 100
1 ≤ Node.val ≤ 100, and every val is unique
There are no repeated edges and no self-loops.
The graph is connected, so every node can be reached from the given node.
"""
from typing import List, Optional

# Definition for Node (provided by LeetCode):
# class Node:
#     def __init__(self, val=0, neighbors=None):
#         self.val = val
#         self.neighbors = neighbors if neighbors is not None else []


class Solution:
    def cloneGraph(self, node: Optional['Node']) -> Optional['Node']:
        pass
