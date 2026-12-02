"""
LeetCode 322 - Coin Change
Category: DynamicProgramming

You're given an integer array coins of different coin denominations and an integer amount.

Return the fewest number of coins needed to make up that amount. If it can't be made with any combination of the coins, return -1.

You have an unlimited supply of each kind of coin.

Examples

Input:  coins = [1, 2, 5], amount = 11
Output: 3             # 11 = 5 + 5 + 1

Input:  coins = [2], amount = 3
Output: -1

Input:  coins = [1], amount = 0
Output: 0

Constraints

1 ≤ length of coins ≤ 12
1 ≤ coins[i] ≤ 2³¹ - 1
0 ≤ amount ≤ 10⁴
"""
from typing import List, Optional


class Solution:
    def coinChange(self, coins: List[int], amount: int) -> int:
        pass
