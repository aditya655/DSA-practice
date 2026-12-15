"""
LeetCode 875 - Koko Eating Bananas
Category: SortingAndSearching

Koko loves to eat bananas. There are n piles of bananas, and pile i has piles[i] bananas. The guards have left and will come back in h hours.

Koko picks an eating speed of k bananas per hour. Each hour, she chooses one pile and eats k bananas from it. If the pile has fewer than k bananas, she eats all of them and won't eat any more during that hour.

Koko likes to eat slowly, but she wants to finish all the bananas before the guards return.

Return the minimum integer k that lets her eat all the bananas within h hours.

Examples

Input:  piles = [3, 6, 7, 11], h = 8
Output: 4

Input:  piles = [30, 11, 23, 4, 20], h = 5
Output: 30

Input:  piles = [30, 11, 23, 4, 20], h = 6
Output: 23

Constraints

1 ≤ length of piles ≤ 10⁴
length of piles ≤ h ≤ 10⁹
1 ≤ piles[i] ≤ 10⁹
"""
from typing import List, Optional


class Solution:
    def minEatingSpeed(self, piles: list[int], h: int) -> int:
        lo, hi = 1, max(piles)
        while lo <= hi:
            mid = (lo + hi) // 2
            hours = sum((pile + mid - 1) // mid for pile in piles)
            if hours <= h:
                hi = mid - 1
            else:
                lo = mid + 1
        return lo
