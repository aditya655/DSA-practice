// LeetCode 88 - Merge Sorted Array
// Category: Array
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given two integer arrays nums1 and nums2, each sorted in non-decreasing order, and two integers m and n: the number of real elements in nums1 and nums2.

Merge nums2 into nums1 so that nums1 ends up as one sorted array. Don't return anything; modify nums1 in place.
nums1 has length m + n. Its first m slots hold the real elements and the last n slots are 0s you can overwrite.

Examples

Input:  nums1 = [1, 2, 3, 0, 0, 0], m = 3, nums2 = [2, 5, 6], n = 3
Output: nums1 = [1, 2, 2, 3, 5, 6]

Input:  nums1 = [1], m = 1, nums2 = [], n = 0
Output: nums1 = [1]

Input:  nums1 = [0], m = 0, nums2 = [1], n = 1
Output: nums1 = [1]

Constraints

0 ≤ m, n ≤ 200
1 ≤ m + n ≤ 200
-10⁹ ≤ nums1[i], nums2[j] ≤ 10⁹

Follow-up: can you do it in O(m + n) time?
*/

package Array.MergeSortedArray;

import java.util.*;

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        for(int i = m, j = 0; j < n; i++, j++){
            nums1[i] = nums2[j];

        }
        Arrays.sort(nums1);
        // TODO
    }
}
