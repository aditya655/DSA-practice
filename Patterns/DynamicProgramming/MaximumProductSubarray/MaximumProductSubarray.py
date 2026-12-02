"""
LeetCode 152 - Maximum Product Subarray
Category: DynamicProgramming

Given an integer array nums, find a subarray (contiguous, non-empty) with the largest product, and return that product.

The answer is guaranteed to fit in a 32-bit integer.

Examples

Input:  nums = [2, 3, -2, 4]
Output: 6             # [2, 3]

Input:  nums = [-2, 0, -1]
Output: 0             # [-2, -1] isn't contiguous, so the answer can't be 2

Constraints

1 ≤ length of nums ≤ 2 * 10⁴
-10 ≤ nums[i] ≤ 10
The product of any prefix or suffix of nums fits in a 32-bit integer.
"""
from typing import List, Optional


class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        pass
