"""
LeetCode 11 - Container With Most Water
Category: TwoPointers

You're given an integer array height of length n. There are n vertical lines, and line i goes from (i, 0) up to (i, height[i]).

Pick two lines that, together with the x-axis, form a container holding as much water as possible. Return that maximum amount of water.

You can't tilt the container.

Examples

Input:  height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
Output: 49            # lines at index 1 (height 8) and index 8 (height 7): 7 * (8 - 1) = 49

Input:  height = [1, 1]
Output: 1

Constraints

n == length of height
2 ≤ n ≤ 10⁵
0 ≤ height[i] ≤ 10⁴
"""
from typing import List, Optional


class Solution:
    def maxArea(self, height: List[int]) -> int:
        l,r = 0, len(height)-1
        maxArea = 0
        while l < r:
            area = (r - l) * min(height[l],height[r])
            maxArea = max(area,maxArea)
            if height[l] < height[r]: l += 1
            else: r -= 1
        return maxArea 
