// LeetCode 74 - Search a 2D Matrix
// Category: SortingAndSearching
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an m x n integer matrix with these two properties:
- Each row is sorted in non-decreasing order.
- The first integer of each row is greater than the last integer of the previous row.

Given an integer target, return true if target is in the matrix, otherwise false.

Your solution must run in O(log(m * n)) time.

Examples

Input:  matrix = [[1, 3, 5, 7],
                  [10, 11, 16, 20],
                  [23, 30, 34, 60]], target = 3
Output: true

Input:  same matrix, target = 13
Output: false

Constraints

1 ≤ m, n ≤ 100
-10⁴ ≤ matrix[i][j], target ≤ 10⁴
*/

package SortingAndSearching.SearchA2DMatrix;

import java.util.*;

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length, cols = matrix[0].length;
        int l = 0, r = rows * cols - 1;
        while(l <= r){
            int mid = l + (r-l) / 2;
            int val = matrix[mid/cols][mid % cols];
            if(val == target) return true;
            else if(val > target) r = mid - 1;
            else l = mid + 1;
        }
        return false; 
}
}
