"""
LeetCode 238 - Product of Array Except Self
Category: Array

Given an integer array nums, return an array answer where answer[i] is the product of every element of nums except nums[i].

The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.
You must run in O(n) time and you may NOT use the division operator.

Examples

Input:  nums = [1, 2, 3, 4]
Output: [24, 12, 8, 6]

Input:  nums = [-1, 1, 0, -3, 3]
Output: [0, 0, 9, 0, 0]

Constraints

2 ≤ length of nums ≤ 10⁵
-30 ≤ nums[i] ≤ 30

Follow-up: can you do it with O(1) extra space? (The output array doesn't count.)
"""
from typing import List, Optional


class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        n = len(nums)
        answer = [0] * n

        # Pass 1: answer[i] = product of everything before i
        running = 1
        for i in range(n):
            answer[i] = running
            running *= nums[i]

        # Pass 2: multiply in the product of everything after i
        running = 1
        for i in reversed(range(n)):
            answer[i] *= running   # *= not = : keep the left product already there
            running *= nums[i]
        return answer
        
