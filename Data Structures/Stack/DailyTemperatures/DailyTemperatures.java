// LeetCode 739 - Daily Temperatures
// Category: Stack
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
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
*/

package Stack.DailyTemperatures;

import java.util.*;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> index = new Stack<>();
        int[] warmerDays = new int[temperatures.length];
        for(int i = 0; i < temperatures.length; i++){
            while(!index.isEmpty() && temperatures[i] > temperatures[index.peek()]){
                int j = index.pop();
                warmerDays[j] = i - j;
            }
            index.push(i);
           
        }
    return warmerDays;
 }
}
