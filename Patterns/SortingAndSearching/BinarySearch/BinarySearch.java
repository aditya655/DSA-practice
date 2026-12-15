// LeetCode 704 - Binary Search
// Category: SortingAndSearching
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an array of integers nums sorted in ascending order and an integer target, search for target in nums. If it exists, return its index; otherwise return -1.

Your algorithm must run in O(log n) time.

Examples

Input:  nums = [-1, 0, 3, 5, 9, 12], target = 9
Output: 4

Input:  nums = [-1, 0, 3, 5, 9, 12], target = 2
Output: -1

Constraints

1 ≤ length of nums ≤ 10⁴
-10⁴ < nums[i], target < 10⁴
All the integers in nums are unique.
nums is sorted in ascending order.
*/

package SortingAndSearching.BinarySearch;

import java.util.*;

class Solution {
    public int search(int[] nums, int target) {
        int l = 0,r = nums.length-1;
    
        while(l <= r){
            int mid = l + (r-l) / 2;
            if(nums[mid] == target) return mid;
            else if(nums[mid] > target) r = mid - 1;
            else l = mid + 1;
        }
        return -1;
    }
}
