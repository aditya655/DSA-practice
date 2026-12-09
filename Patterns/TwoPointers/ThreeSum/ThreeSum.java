// LeetCode 15 - 3Sum
// Category: TwoPointers
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] where i, j and k are all different and nums[i] + nums[j] + nums[k] == 0.

The answer must not contain duplicate triplets. The order of the output, and of the numbers inside each triplet, doesn't matter.

Examples

Input:  nums = [-1, 0, 1, 2, -1, -4]
Output: [[-1, -1, 2], [-1, 0, 1]]

Input:  nums = [0, 1, 1]
Output: []

Input:  nums = [0, 0, 0]
Output: [[0, 0, 0]]

Constraints

3 ≤ length of nums ≤ 3000
-10⁵ ≤ nums[i] ≤ 10⁵
*/

package TwoPointers.ThreeSum;

import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplets = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            int l = i + 1, r = nums.length - 1;
            while (l < r){
                if(nums[l] + nums[r] + nums[i] == 0 &&        (!triplets.contains(Arrays.asList(nums[i],nums[l],nums[r])))){
                    triplets.add(Arrays.asList(nums[i],nums[l],nums[r]));
                }
                else if(nums[l] + nums[r] + nums[i] > 0) r--;
                else l++;
            }
        }
        
        return triplets; 
    }
}
