// LeetCode 41 - First Missing Positive
// Category: Array
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an unsorted integer array nums, return the smallest positive integer (1, 2, 3, ...) that does not appear in nums.

You must run in O(n) time and use O(1) auxiliary space.

Examples

Input:  nums = [1, 2, 0]
Output: 3

Input:  nums = [3, 4, -1, 1]
Output: 2

Input:  nums = [7, 8, 9, 11, 12]
Output: 1

Constraints

1 ≤ length of nums ≤ 10⁵
-2³¹ ≤ nums[i] ≤ 2³¹ - 1
*/

package Array.FirstMissingPositive;

import java.util.*;

class Solution {
    public int firstMissingPositive(int[] nums) {
        int firstPosNum = Integer.MAX_VALUE;
        int lastPosNum = Integer.MIN_VALUE;
        boolean hasPositive = false;
        for(int num:nums){
            if(num < 1)
                continue;
            hasPositive = true;
            if(num < firstPosNum)  firstPosNum = num;
            if(num > lastPosNum) lastPosNum = num;
        }

        if(!hasPositive || firstPosNum > 1)
            return 1;
        
    }
}
