// LeetCode 572 - Subtree of Another Tree
// Category: Tree
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given the roots of two binary trees root and subRoot, return true if root contains a subtree with exactly the same structure and values as subRoot.

A subtree of a tree is a node in that tree plus all of its descendants. The whole tree counts as a subtree of itself.

Examples

Input:  root = [3, 4, 5, 1, 2], subRoot = [4, 1, 2]
Output: true

Input:  root = [3, 4, 5, 1, 2, null, null, null, null, 0], subRoot = [4, 1, 2]
Output: false         # the 4-subtree in root also has a 0 under the 2

Constraints

1 ≤ number of nodes in root ≤ 2000
1 ≤ number of nodes in subRoot ≤ 1000
-10⁴ ≤ Node.val ≤ 10⁴
*/

package Tree.SubtreeOfAnotherTree;

import java.util.*;
import Common.TreeNode;

class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root == null && subRoot == null) return true;

        if(root == null || subRoot == null) return false;

        if(isSameTree(root,subRoot)) return true; 

        return isSubtree(root.left,subRoot) || 
            isSubtree(root.right,subRoot);
        
    }

    public boolean isSameTree(TreeNode root, TreeNode subRoot){

        if(root == null && subRoot == null) return true;

        if(root == null || subRoot == null) return false;

        if(root.val != subRoot.val) return false;

        return isSameTree(root.left,subRoot.left) && isSameTree(root.right, subRoot.right);

    }
}
