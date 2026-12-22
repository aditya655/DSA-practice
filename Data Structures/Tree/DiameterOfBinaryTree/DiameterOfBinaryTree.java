// LeetCode 543 - Diameter of Binary Tree
// Category: Tree
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given the root of a binary tree, return the length of its diameter: the longest path between any two nodes, measured in edges. The path may or may not pass through the root.

Examples

Input:  root = [1, 2, 3, 4, 5]
Output: 3             # path 4 -> 2 -> 1 -> 3 or 5 -> 2 -> 1 -> 3

Input:  root = [1, 2]
Output: 1

Constraints

1 ≤ number of nodes ≤ 10⁴
-100 ≤ Node.val ≤ 100
*/

package Tree.DiameterOfBinaryTree;

import java.util.*;
import Common.TreeNode;

class Solution {
    private int best;

    public int diameterOfBinaryTree(TreeNode root) {
      best = 0;
      depth(root);
      return best;
    
    }

    public int depth(TreeNode node){
        if(node == null) return 0;

        int left = depth(node.left);
        int right = depth(node.right);

        best = Math.max(best, left+right);
        return Math.max(left,right) + 1;
    }
}
