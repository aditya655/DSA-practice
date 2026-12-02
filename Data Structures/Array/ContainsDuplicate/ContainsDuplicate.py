"""
LeetCode 217 - Contains Duplicate
Category: Array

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
"""
from typing import List, Optional


class Solution:
    def containsDuplicate(self, nums: List[int]) -> bool:
        s = set();
        for num in nums:
            if(num in s):
                return True;
            s.add(num);
        return False;
        
            
        
