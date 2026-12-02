// LeetCode 703 - Kth Largest Element in a Stream
// Category: PriorityQueue
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're running a ranking system that keeps receiving new test scores. After each new score, you must report the kth highest score seen so far.

Implement the KthLargest class:
- KthLargest(int k, int[] nums): initializes the object with k and the initial scores in nums.
- int add(int val): adds val to the scores and returns the kth largest score so far.

Example

Input:  ["KthLargest", "add", "add", "add", "add", "add"]
        [[3, [4, 5, 8, 2]], [3], [5], [10], [9], [4]]
Output: [null, 4, 5, 5, 8, 8]

Explanation:
add(3)  -> 4     # scores: [2, 3, 4, 5, 8]
add(5)  -> 5     # scores: [2, 3, 4, 5, 5, 8]
add(10) -> 5     # scores: [2, 3, 4, 5, 5, 8, 10]
add(9)  -> 8
add(4)  -> 8

Constraints

0 ≤ length of nums ≤ 10⁴
1 ≤ k ≤ length of nums + 1
-10⁴ ≤ nums[i], val ≤ 10⁴
At most 10⁴ calls to add.
*/

package PriorityQueue.KthLargestElementInAStream;

import java.util.*;

class KthLargest {
    public KthLargest(int k, int[] nums) {
        // TODO
    }

    public int add(int val) {
        return 0; // TODO
    }
}
