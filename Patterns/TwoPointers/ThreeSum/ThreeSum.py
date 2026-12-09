"""
LeetCode 15 - 3Sum
Category: TwoPointers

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
"""
from typing import List, Optional


class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        triplets = []
        nums.sort()
        for i in range(len(nums)) :
            l, r = i + 1, len(nums) - 1
            while l < r:
                if nums[l] + nums[r] + nums[i] == 0 and         [nums[i],nums[l],nums[r]] not in triplets:
                    triplets.append([nums[i],nums[l],nums[r]])
                
                elif nums[l] + nums[r] + nums[i] > 0: r -= 1
                else: l += 1
        return triplets 
