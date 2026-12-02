// LeetCode 518 - Coin Change II
// Category: DynamicProgramming
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an integer array coins of different coin denominations and an integer amount.

Return the number of combinations that make up that amount. If it can't be made with any combination of the coins, return 0.

You have an unlimited supply of each kind of coin. Order doesn't matter: 1 + 2 and 2 + 1 are the same combination.

The answer is guaranteed to fit in a signed 32-bit integer.

Examples

Input:  amount = 5, coins = [1, 2, 5]
Output: 4
# 5 = 5
# 5 = 2 + 2 + 1
# 5 = 2 + 1 + 1 + 1
# 5 = 1 + 1 + 1 + 1 + 1

Input:  amount = 3, coins = [2]
Output: 0

Input:  amount = 10, coins = [10]
Output: 1

Constraints

1 ≤ length of coins ≤ 300
1 ≤ coins[i] ≤ 5000
All the values of coins are unique.
0 ≤ amount ≤ 5000
*/

package DynamicProgramming.CoinChangeII;

import java.util.*;

class Solution {
    public int change(int amount, int[] coins) {
        return 0; // TODO
    }
}
