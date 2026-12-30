// LeetCode 1448 - Count Good Nodes in Binary Tree
// Category: Tree
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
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
*/

package Tree.CountGoodNodesInBinaryTree;

import java.util.*;
import Common.TreeNode;

class Solution {
    public int goodNodes(TreeNode root) {
        return dst(root,Integer.MIN_VALUE);
    }

    public int dst(TreeNode node, int max){

        if(node == null) return 0;

        int goodNodes = 0;
        if(node.val >= max) goodNodes++;

        max = Math.max(node.val,max);

        goodNodes += dst(node.left,max);
        goodNodes += dst(node.right,max);

        return goodNodes;

    }
}
