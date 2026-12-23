// LeetCode 100 - Same Tree
// Category: Tree
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given the roots of two binary trees p and q, return true if they are the same: identical structure and identical values in every node.

Examples

Input:  p = [1, 2, 3], q = [1, 2, 3]
Output: true

Input:  p = [1, 2], q = [1, null, 2]
Output: false

Input:  p = [1, 2, 1], q = [1, 1, 2]
Output: false

Constraints

0 ≤ number of nodes in each tree ≤ 100
-10⁴ ≤ Node.val ≤ 10⁴
*/

package Tree.SameTree;

import java.util.*;
import Common.TreeNode;

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {

        if(q == null && p == null) return true;

        if(p == null || q == null) return false;

        if(p.val != q.val) return false; 
        
        return isSameTree(p.left,q.left) && isSameTree(p.right,q.right);

       

    }
}
