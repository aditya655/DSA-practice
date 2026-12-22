// LeetCode 110 - Balanced Binary Tree
// Category: Tree
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given a binary tree, determine whether it is height-balanced.

A height-balanced tree is one where, for every node, the heights of the left and right subtrees differ by at most 1.

Examples

Input:  root = [3, 9, 20, null, null, 15, 7]
Output: true

                         3
                        / \
                       9        20
                      / \      /
                    null null  15
                               / 
                               7

Input:  root = [1, 2, 2, 3, 3, null, null, 4, 4]
Output: false

Input:  root = []
Output: true

Constraints

0 ≤ number of nodes ≤ 5000
-10⁴ ≤ Node.val ≤ 10⁴
*/

package Tree.BalancedBinaryTree;

import java.util.*;
import Common.TreeNode;

class Solution {

    public boolean isBalanced(TreeNode root) {
        if(root == null) return true;
      
        int left = height(root.left);
        int right = height(root.right);
        int diff = Math.abs(left-right);


        return diff <= 1 && isBalanced(root.left) && isBalanced(root.right);
        
    }

    public int height(TreeNode node){
        if (node == null) return 0;

        return Math.max(height(node.left),height(node.right))+1;

    }
}
