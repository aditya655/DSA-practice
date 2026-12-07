// LeetCode 121 - Best Time to Buy and Sell Stock
// Category: SlidingWindow
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an array prices where prices[i] is a stock's price on day i.

You want to maximize your profit by choosing a single day to buy one share and a different, later day to sell it.

Return the maximum profit you can get from this transaction. If you can't make any profit, return 0.

Examples

Input:  prices = [7, 1, 5, 3, 6, 4]
Output: 5             # buy on day 1 (price 1), sell on day 4 (price 6)
# Buying on day 1 and selling on day 0 isn't allowed: you must buy before you sell.

Input:  prices = [7, 6, 4, 3, 1]
Output: 0             # prices only go down, so no profitable trade exists

Constraints

1 ≤ length of prices ≤ 10⁵
0 ≤ prices[i] ≤ 10⁴
*/

package SlidingWindow.BestTimeToBuyAndSellStock;

import java.util.*;

class Solution {
    public int maxProfit(int[] prices) {
        int buy = 0, sell = 1;
        int maxProfit = 0;

       for(int i = 0; i < prices.length-1; i++){
           if(prices[buy] > prices[sell])
             buy = sell;
           
           else
             maxProfit = Math.max(prices[sell] - prices[buy], maxProfit);
           sell++;
       }
       return maxProfit; 
    }
}
