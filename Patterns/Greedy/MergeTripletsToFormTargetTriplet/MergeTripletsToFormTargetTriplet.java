// LeetCode 1899 - Merge Triplets to Form Target Triplet
// Category: Greedy
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
A triplet is an array of three integers. You're given a 2D array triplets where triplets[i] = [ai, bi, ci], and a target triplet [x, y, z] that you want to obtain.

You can apply this operation any number of times (including zero):
- Pick two indices i != j and update triplets[j] to [max(ai, aj), max(bi, bj), max(ci, cj)].
For example, with triplets[i] = [2, 5, 3] and triplets[j] = [1, 7, 5], triplets[j] becomes [max(2, 1), max(5, 7), max(3, 5)] = [2, 7, 5].

Return true if target can end up as an element of triplets, otherwise false.

Examples

Input:  triplets = [[2, 5, 3], [1, 8, 4], [1, 7, 5]], target = [2, 7, 5]
Output: true
# Combine the first and last triplets: [[2,5,3], [1,8,4], [2,7,5]]. The target is now in the list.

Input:  triplets = [[3, 4, 5], [4, 5, 6]], target = [3, 2, 5]
Output: false

Input:  triplets = [[2, 5, 3], [2, 3, 4], [1, 2, 5], [5, 2, 3]], target = [5, 5, 5]
Output: true

Constraints

1 ≤ length of triplets ≤ 10⁵
triplets[i].length == target.length == 3
1 ≤ ai, bi, ci, x, y, z ≤ 1000
*/

package Greedy.MergeTripletsToFormTargetTriplet;

import java.util.*;

class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        return false; // TODO
    }
}
