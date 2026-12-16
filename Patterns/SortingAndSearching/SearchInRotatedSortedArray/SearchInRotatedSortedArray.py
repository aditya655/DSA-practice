"""
LeetCode 33 - Search in Rotated Sorted Array
Category: SortingAndSearching

There's an integer array nums sorted in ascending order, with distinct values.

Before being passed to your function, nums may have been rotated at some unknown pivot index k (1 ≤ k < length of nums), so it becomes [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]. For example, [0, 1, 2, 4, 5, 6, 7] might be rotated at index 3 to become [4, 5, 6, 7, 0, 1, 2].

Given the (possibly rotated) array nums and an integer target, return the index of target if it's in nums, or -1 if it isn't.

Your algorithm must run in O(log n) time.

Examples

Input:  nums = [4, 5, 6, 7, 0, 1, 2], target = 0
Output: 4

Input:  nums = [4, 5, 6, 7, 0, 1, 2], target = 3
Output: -1

Input:  nums = [1], target = 0
Output: -1

Constraints

1 ≤ length of nums ≤ 5000
-10⁴ ≤ nums[i], target ≤ 10⁴
All values of nums are unique.
nums is an ascending array that may have been rotated.
"""
from typing import List, Optional


class Solution:
    def search(self, nums: List[int], target: int) -> int:
       l,r = 0, len(nums) - 1
       while l <= r:
            mid = l + (r-l) // 2
            if nums[mid] == target: return mid

            elif nums[mid] > nums[r]:
                if nums[l] <= target and target < nums[mid]:
                      r = mid - 1
                else:
                      l = mid + 1
            else:
                if nums[mid] < target and target <= nums[r]:
                    l = mid + 1
                else:
                    r = mid - 1
       return -1 
