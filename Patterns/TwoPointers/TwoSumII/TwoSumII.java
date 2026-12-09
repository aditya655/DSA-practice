// LeetCode 167 - Two Sum II - Input Array Is Sorted
// Category: TwoPointers
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given a 1-indexed array of integers numbers that is already sorted in non-decreasing order. Find two numbers that add up to a given target. Call their indices index1 and index2, with 1 ≤ index1 < index2 ≤ length of numbers.

Return [index1, index2] (the 1-based indices).

There is exactly one solution, and you can't use the same element twice.

Your solution must use only constant extra space.

Examples

Input:  numbers = [2, 7, 11, 15], target = 9
Output: [1, 2]        # 2 + 7 = 9

Input:  numbers = [2, 3, 4], target = 6
Output: [1, 3]

Input:  numbers = [-1, 0], target = -1
Output: [1, 2]

Constraints

2 ≤ length of numbers ≤ 3 * 10⁴
-1000 ≤ numbers[i] ≤ 1000
numbers is sorted in non-decreasing order.
-1000 ≤ target ≤ 1000
There is exactly one solution.
*/

package TwoPointers.TwoSumII;

import java.util.*;

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while(left < right){
            if(numbers[left] + numbers[right] == target)
                return new int [] {left+1,right+1};
            else if(numbers[left] + numbers[right] > target)
                right--;
            else left++;
        }

        return new int[] {-1, -1};
    }
}
