// LeetCode 312 - Burst Balloons
// Category: DynamicProgramming
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given n balloons, indexed 0 to n - 1. Each balloon has a number painted on it, given by the array nums. You must burst all of them.

When you burst balloon i, you earn nums[i - 1] * nums[i] * nums[i + 1] coins, where i - 1 and i + 1 are the balloons currently next to it. If i - 1 or i + 1 goes past either end of the array, treat it as a balloon with 1 painted on it.

Return the maximum coins you can collect by bursting the balloons in the best order.

Examples

Input:  nums = [3, 1, 5, 8]
Output: 167
# nums = [3,1,5,8] -> [3,5,8] -> [3,8] -> [8] -> []
# coins = 3*1*5 + 3*5*8 + 1*3*8 + 1*8*1 = 167

Input:  nums = [1, 5]
Output: 10

Constraints

n == length of nums
1 ≤ n ≤ 300
0 ≤ nums[i] ≤ 100
*/

package DynamicProgramming.BurstBalloons;

import java.util.*;

class Solution {
    public int maxCoins(int[] nums) {
        return 0; // TODO
    }
}
