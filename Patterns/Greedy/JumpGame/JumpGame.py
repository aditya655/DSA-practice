"""
LeetCode 55 - Jump Game
Category: Greedy

You're given an integer array nums. You start at the first index, and nums[i] is the maximum jump length from position i.

Return true if you can reach the last index, otherwise false.

Examples

Input:  nums = [2, 3, 1, 1, 4]
Output: true          # jump 1 step to index 1, then 3 steps to the end

Input:  nums = [3, 2, 1, 0, 4]
Output: false         # every path gets stuck at index 3, whose max jump is 0

Constraints

1 ≤ length of nums ≤ 10⁴
0 ≤ nums[i] ≤ 10⁵
"""
from typing import List, Optional


class Solution:
    def canJump(self, nums: List[int]) -> bool:
        pass
