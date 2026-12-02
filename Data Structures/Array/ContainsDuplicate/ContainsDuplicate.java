// LeetCode 217 - Contains Duplicate
// Category: Array
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an integer array nums, return true if any value appears at least twice. Return false if every element is distinct.

Examples

Input:  nums = [1, 2, 3, 1]
Output: true

Input:  nums = [1, 2, 3, 4]
Output: false

Input:  nums = [1, 1, 1, 3, 3, 4, 3, 2, 4, 2]
Output: true

Constraints

1 ≤ length of nums ≤ 10⁵
-10⁹ ≤ nums[i] ≤ 10⁹
*/

package Array.ContainsDuplicate;

import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<Integer>();
        for(int num:nums){
            if(seen.contains(num))
                return true;
            seen.add(num);
        }
        return false;
    }
}
