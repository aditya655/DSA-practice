// LeetCode 494 - Target Sum
// Category: DynamicProgramming
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an integer array nums and an integer target.

Build an expression by putting either '+' or '-' in front of every number in nums and then concatenating them. For example, with nums = [2, 1] you could build "+2-1", which evaluates to 1.

Return the number of different expressions you can build that evaluate to target.

Examples

Input:  nums = [1, 1, 1, 1, 1], target = 3
Output: 5
# -1 + 1 + 1 + 1 + 1 = 3
# +1 - 1 + 1 + 1 + 1 = 3
# +1 + 1 - 1 + 1 + 1 = 3
# +1 + 1 + 1 - 1 + 1 = 3
# +1 + 1 + 1 + 1 - 1 = 3

Input:  nums = [1], target = 1
Output: 1

Constraints

1 ≤ length of nums ≤ 20
0 ≤ nums[i] ≤ 1000
0 ≤ sum of nums ≤ 1000
-1000 ≤ target ≤ 1000
*/

package DynamicProgramming.TargetSum;

import java.util.*;

class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return 0; // TODO
    }
}
