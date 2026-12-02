"""
LeetCode 287 - Find the Duplicate Number
Category: Array

You're given an array nums of n + 1 integers where every value is in the range [1, n]. Exactly one value is repeated (it may appear two or more times). Return that repeated value.

You must not modify nums and must use only constant extra space.

Examples

Input:  nums = [1, 3, 4, 2, 2]
Output: 2

Input:  nums = [3, 1, 3, 4, 2]
Output: 3

Input:  nums = [3, 3, 3, 3, 3]
Output: 3

Constraints

1 ≤ n ≤ 10⁵
length of nums = n + 1
1 ≤ nums[i] ≤ n
Exactly one value repeats; all others appear once.

Follow-up: can you prove a duplicate must exist? Can you solve it in linear time?
"""
from typing import List, Optional


class Solution:
    def findDuplicate(self, nums: List[int]) -> int:
        slow = nums[0]
        fast = nums[0]

        while True:
            slow = nums[slow]
            fast = nums[nums[fast]]
            if slow == fast:
                break
            
        slow = nums[0]
        while slow != fast:
            slow = nums[slow]
            fast = nums[fast]
        return slow

