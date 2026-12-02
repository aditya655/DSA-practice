// LeetCode 1 - Two Sum
// Category: Array
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
    You're given an array of integers nums and an integer target. Return the indices of the two numbers that add up to target.

Every input has exactly one valid answer.
You can't use the same element twice. The two indices must be different, but the values can be equal.
You can return the two indices in any order.

Examples

Input:  nums = [2, 7, 11, 15], target = 9
Output: [0, 1]        # nums[0] + nums[1] = 2 + 7 = 9

Input:  nums = [3, 2, 4], target = 6
Output: [1, 2]        # 2 + 4 = 6

Input:  nums = [3, 3], target = 6
Output: [0, 1]

Constraints

2 ≤ length of nums ≤ 10⁴
-10⁹ ≤ nums[i] ≤ 10⁹
-10⁹ ≤ target ≤ 10⁹

Follow-up: the obvious solution is O(n²). Can you get it under that?
*/

package Array.TwoSum;

import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer,Integer> seen = new HashMap<>();

       for (int i = 0; i < nums.length; i++){
        int complement = target - nums[i];

        if(seen.containsKey(complement))
            return new int[] {seen.get(complement), i};

        seen.put(nums[i],i);
        }

        return new int[0];
    }
}
