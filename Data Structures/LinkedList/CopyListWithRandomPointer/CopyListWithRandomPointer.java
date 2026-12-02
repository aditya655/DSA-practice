// LeetCode 138 - Copy List with Random Pointer
// Category: LinkedList
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given a linked list of length n where each node has two pointers: next, and random, which can point to any node in the list or to null.

Build a deep copy of the list: n brand-new nodes with the same values, where each new node's next and random point to the matching NEW nodes. No pointer in the copy may point to a node in the original list.

Return the head of the copied list.

(In the examples, each node is shown as [val, random_index], where random_index is the index of the node random points to, or null.)

Examples

Input:  head = [[7, null], [13, 0], [11, 4], [10, 2], [1, 0]]
Output: [[7, null], [13, 0], [11, 4], [10, 2], [1, 0]]

Input:  head = [[1, 1], [2, 1]]
Output: [[1, 1], [2, 1]]

Input:  head = [[3, null], [3, 0], [3, null]]
Output: [[3, null], [3, 0], [3, null]]

Constraints

0 ≤ n ≤ 1000
-10⁴ ≤ Node.val ≤ 10⁴
Node.random is null or points to a node in the list.
*/

package LinkedList.CopyListWithRandomPointer;

import java.util.*;
import Common.RandomList.Node;

class Solution {
    public Node copyRandomList(Node head) {
        return null; // TODO
    }
}
