// LeetCode 153 - Find Minimum in Rotated Sorted Array
// Category: SortingAndSearching
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Suppose an array of length n sorted in ascending order is rotated between 1 and n times. For example, nums = [0, 1, 2, 4, 5, 6, 7] might become:
- [4, 5, 6, 7, 0, 1, 2] if it was rotated 4 times.
- [0, 1, 2, 4, 5, 6, 7] if it was rotated 7 times.

Rotating [a[0], a[1], ..., a[n-1]] once gives [a[n-1], a[0], a[1], ..., a[n-2]].

Given the rotated array nums of unique elements, return its minimum element.

Your algorithm must run in O(log n) time.

Examples

Input:  nums = [3, 4, 5, 1, 2]
Output: 1             # the original [1, 2, 3, 4, 5] was rotated 3 times

Input:  nums = [4, 5, 6, 7, 0, 1, 2]
Output: 0

Input:  nums = [11, 13, 15, 17]
Output: 11            # rotated 4 times, back to the original order

Constraints

n == length of nums
1 ≤ n ≤ 5000
-5000 ≤ nums[i] ≤ 5000
All the integers in nums are unique.
nums is sorted and rotated between 1 and n times.
*/

package SortingAndSearching.FindMinimumInRotatedSortedArray;

import java.util.*;

class Solution {
    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1;
        while(l < r){
            int mid = l + (r-l) / 2;
            if(nums[mid] > nums[r]) l = mid + 1;
            else r = mid;
        }

        return nums[l]; 
    }
}
