"""
LeetCode 1 - Two Sum
Category: Array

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
"""
from typing import List, Optional


class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
       seen = {}

       for i, num in enumerate(nums):
           complement = target - num

           if complement in seen:
               return [seen[complement], i];
           seen[num] = i;
       return []
