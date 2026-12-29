// LeetCode 199 - Binary Tree Right Side View
// Category: Tree
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given the root of a binary tree, imagine standing on its right side. Return the values of the nodes you can see, ordered from top to bottom.

Examples

Input:  root = [1, 2, 3, null, 5, null, 4]
Output: [1, 3, 4]

Input:  root = [1, 2, 3, 4, null, null, null, 5]
Output: [1, 3, 4, 5]  # the deep left node 5 is visible because nothing is to its right

Input:  root = [1, null, 3]
Output: [1, 3]

Input:  root = []
Output: []

Constraints

0 ≤ number of nodes ≤ 100
-100 ≤ Node.val ≤ 100
*/

package Tree.BinaryTreeRightSideView;

import java.util.*;
import Common.TreeNode;

class Solution {
    public List<Integer> rightSideView(TreeNode root) {
       List<Integer> rightSide = new ArrayList<>();
       traverseRight(root,0,rightSide);
       return rightSide;
    }

    public void traverseRight(TreeNode node, int depth, List<Integer> right){
        if(node == null) return;

        if(depth == right.size()) right.add(node.val);
        
        traverseRight(node.right, depth+1, right);
        traverseRight(node.left, depth+1, right);

    }
}
