// LeetCode 104 - Maximum Depth of Binary Tree
// Category: Tree
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given the root of a binary tree, return its maximum depth: the number of nodes on the longest path from the root down to a leaf.

(Trees in the examples are written in level order, with null for a missing child.)

Examples

Input:  root = [3, 9, 20, null, null, 15, 7]
Output: 3

Input:  root = [1, null, 2]
Output: 2

Constraints

0 ≤ number of nodes ≤ 10⁴
-100 ≤ Node.val ≤ 100
*/

package Tree.MaximumDepthOfBinaryTree;

import java.util.*;
import Common.TreeNode;

class Solution {
    public int maxDepth(TreeNode root) {
        if(root == null) return 0; 

        return Math.max( maxDepth(root.left),maxDepth(root.right)) + 1;
    }
}
