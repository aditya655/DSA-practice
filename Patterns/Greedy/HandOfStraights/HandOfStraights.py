"""
LeetCode 846 - Hand of Straights
Category: Greedy

Alice has some cards, each with a number written on it. She wants to rearrange them into groups so that every group has exactly groupSize cards, and each group is groupSize consecutive numbers.

Given an integer array hand where hand[i] is the number on the ith card, and an integer groupSize, return true if she can do it, otherwise false.

Examples

Input:  hand = [1, 2, 3, 6, 2, 3, 4, 7, 8], groupSize = 3
Output: true          # [1, 2, 3], [2, 3, 4], [6, 7, 8]

Input:  hand = [1, 2, 3, 4, 5], groupSize = 4
Output: false         # 5 cards can't be split into groups of 4

Constraints

1 ≤ length of hand ≤ 10⁴
0 ≤ hand[i] ≤ 10⁹
1 ≤ groupSize ≤ length of hand
"""
from typing import List, Optional


class Solution:
    def isNStraightHand(self, hand: List[int], groupSize: int) -> bool:
        pass
