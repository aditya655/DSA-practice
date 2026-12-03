"""
LeetCode 169 - Majority Element
Category: Array

Given an array nums of size n, return the majority element: the value that appears more than n / 2 times (rounded down). You can assume the majority element always exists.

Examples

Input:  nums = [3, 2, 3]
Output: 3

Input:  nums = [2, 2, 1, 1, 1, 2, 2]
Output: 2

Constraints

1 ≤ n ≤ 5 * 10⁴
-10⁹ ≤ nums[i] ≤ 10⁹

Follow-up: can you solve it in O(n) time and O(1) extra space?
"""
from typing import List, Optional


class Solution:
    def majorityElement(self, nums: List[int]) -> int:
        freq = {}
        for num in nums:
            if num not in freq:
             freq[num] = 1
            else:
             freq[num] += 1
            
        maxCount = max(freq.values())
        key = 0

        for k,v in freq.items():
            if(v == maxCount):
                key = k
                return k
        return key; 
