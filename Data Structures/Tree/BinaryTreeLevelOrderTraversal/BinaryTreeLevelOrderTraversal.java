// LeetCode 102 - Binary Tree Level Order Traversal
// Category: Tree
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given the root of a binary tree, return the level order traversal of its values: left to right, one level at a time, with each level in its own list.

Examples

Input:  root = [3, 9, 20, null, null, 15, 7]
Output: [[3], [9, 20], [15, 7]]

Input:  root = [1]
Output: [[1]]

Input:  root = []
Output: []

Constraints

0 ≤ number of nodes ≤ 2000
-1000 ≤ Node.val ≤ 1000
*/

package Tree.BinaryTreeLevelOrderTraversal;

import java.util.*;
import Common.TreeNode;

class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        if(root == null) return new ArrayList<>();

        traversal(root,0,result);

        return result;
    }

    public void traversal(TreeNode node, int level, List<List<Integer>> result){

        if(node == null) return;

        if(level == result.size()) result.add(new ArrayList<>());
        result.get(level).add(node.val);

        traversal(node.left,level+1,result);
        traversal(node.right, level+1, result);


    }
}
