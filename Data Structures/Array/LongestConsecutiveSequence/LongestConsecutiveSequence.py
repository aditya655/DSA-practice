"""
LeetCode 128 - Longest Consecutive Sequence
Category: Array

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
"""
from typing import List, Optional


class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        if not nums: return 0

        longest = 1
        current = 1
        num_set = set(nums)

        for num in num_set:
            # Only start a walk from the first number of a chain.
            # If num-1 exists, num is in the middle of a chain that
            # will be walked from its real start, so skip it.
            if num-1 in num_set: continue
            current = 1
            cur_num = num
            while cur_num + 1 in num_set:
                cur_num += 1
                current += 1
                longest = max(longest,current)  
        return longest 
