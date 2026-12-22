// LeetCode 226 - Invert Binary Tree
// Category: Tree
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given the root of a binary tree, invert it (mirror it left-to-right, so every node's left and right children are swapped) and return its root.

Examples

Input:  root = [4, 2, 7, 1, 3, 6, 9]
Output: [4, 7, 2, 9, 6, 3, 1]

Input:  root = [2, 1, 3]
Output: [2, 3, 1]

Input:  root = []
Output: []

Constraints

0 ≤ number of nodes ≤ 100
-100 ≤ Node.val ≤ 100
*/

package Tree.InvertBinaryTree;

import java.util.*;
import Common.TreeNode;

class Solution {
    public TreeNode invertTree(TreeNode root) {
        if(root == null) return null;

        TreeNode left = root.left;
        TreeNode right = root.right;

        root.left = right;
        root.right = left;

        invertTree(root.left);
        invertTree(root.right);

        return root; 
    }
}
