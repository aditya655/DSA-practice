// LeetCode 128 - Longest Consecutive Sequence
// Category: Array
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an unsorted array of integers nums, return the length of the longest run of consecutive values (like 4, 5, 6, 7) that can be formed from its elements. The values don't need to be next to each other in the array.

Your algorithm must run in O(n) time.

Examples

Input:  nums = [100, 4, 200, 1, 3, 2]
Output: 4             # 1, 2, 3, 4

Input:  nums = [0, 3, 7, 2, 5, 8, 4, 6, 0, 1]
Output: 9             # 0 through 8

Input:  nums = [1, 0, 1, 2]
Output: 3

Constraints

0 ≤ length of nums ≤ 10⁵
-10⁹ ≤ nums[i] ≤ 10⁹
*/

package Array.LongestConsecutiveSequence;

import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;

        int max = 1;
        int current = 1;
        Set<Integer> set = new HashSet<>();

        for(int num:nums)
            set.add(num);

        for(int num:set){
            // Only start a walk from the first number of a chain.
            // If num-1 exists, num is in the middle of a chain that
            // will be walked from its real start, so skip it.
            if(set.contains(num-1)) continue;

            current = 1;
            int next = num;
            while(set.contains(next+1)){
                next++;
                current++;
                max = Integer.max(max,current);  
            }
        }
        return max; 
    }
}
