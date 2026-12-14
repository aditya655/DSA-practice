"""
LeetCode 739 - Daily Temperatures
Category: Stack

Given an array temperatures of daily temperatures, return an array answer where answer[i] is the number of days you have to wait after day i to get a strictly warmer temperature. If no future day is warmer, answer[i] = 0.

Examples

Input:  temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
Output: [1, 1, 4, 2, 1, 1, 0, 0]

Input:  temperatures = [30, 40, 50, 60]
Output: [1, 1, 1, 0]

Input:  temperatures = [30, 60, 90]
Output: [1, 1, 0]

Constraints

1 ≤ length of temperatures ≤ 10⁵
30 ≤ temperatures[i] ≤ 100
"""
from typing import List, Optional


class Solution:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        index = []
        warmerDays = [0] * len(temperatures)
        for i in range(len(temperatures)):
            while index and temperatures[i] > temperatures[index[-1]]:
                j = index.pop()
                warmerDays[j] = i - j
            
            index.append(i)
        return warmerDays
