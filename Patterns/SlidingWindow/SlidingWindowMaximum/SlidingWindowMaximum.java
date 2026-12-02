// LeetCode 239 - Sliding Window Maximum
// Category: SlidingWindow
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an integer array nums and a sliding window of size k that moves from the far left of the array to the far right, one position at a time. You can only see the k numbers inside the window.

Return an array of the maximum value in the window at each position.

Examples

Input:  nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
Output: [3, 3, 5, 5, 6, 7]

Window position                Max
---------------               -----
[1  3  -1] -3  5  3  6  7       3
 1 [3  -1  -3] 5  3  6  7       3
 1  3 [-1  -3  5] 3  6  7       5
 1  3  -1 [-3  5  3] 6  7       5
 1  3  -1  -3 [5  3  6] 7       6
 1  3  -1  -3  5 [3  6  7]      7

Input:  nums = [1], k = 1
Output: [1]

Constraints

1 ≤ length of nums ≤ 10⁵
-10⁴ ≤ nums[i] ≤ 10⁴
1 ≤ k ≤ length of nums
*/

package SlidingWindow.SlidingWindowMaximum;

import java.util.*;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        return new int[0]; // TODO
    }
}
