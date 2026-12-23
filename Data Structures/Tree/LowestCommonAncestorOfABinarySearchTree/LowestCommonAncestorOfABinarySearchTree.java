// LeetCode 235 - Lowest Common Ancestor of a Binary Search Tree
// Category: Tree
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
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
*/

package Tree.LowestCommonAncestorOfABinarySearchTree;

import java.util.*;
import Common.TreeNode;

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (p.val < root.val && q.val < root.val) return lowestCommonAncestor(root.left, p, q);

        if (p.val > root.val && q.val > root.val) return lowestCommonAncestor(root.right, p, q);

        return root;
    }
}
