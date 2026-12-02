"""
LeetCode 34 - Find First and Last Position of Element in Sorted Array
Category: SortingAndSearching

Given an array of integers nums sorted in non-decreasing order, find the starting and ending index of a given target value.

If target isn't in the array, return [-1, -1].

Your algorithm must run in O(log n) time.

Examples

Input:  nums = [5, 7, 7, 8, 8, 10], target = 8
Output: [3, 4]

Input:  nums = [5, 7, 7, 8, 8, 10], target = 6
Output: [-1, -1]

Input:  nums = [], target = 0
Output: [-1, -1]

Constraints

0 ≤ length of nums ≤ 10⁵
-10⁹ ≤ nums[i], target ≤ 10⁹
nums is a non-decreasing array.
"""
from typing import List, Optional


class Solution:
    def searchRange(self, nums: List[int], target: int) -> List[int]:
        pass
