// LeetCode 973 - K Closest Points to Origin
// Category: PriorityQueue
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an array points where points[i] = [xi, yi] is a point on the X-Y plane, and an integer k. Return the k points closest to the origin (0, 0).

Distance is the usual Euclidean distance: √(x² + y²).
You can return the answer in any order. The answer is guaranteed to be unique (apart from order).

Examples

Input:  points = [[1, 3], [-2, 2]], k = 1
Output: [[-2, 2]]
# Distance of (1, 3) is √10; distance of (-2, 2) is √8, which is smaller.

Input:  points = [[3, 3], [5, -1], [-2, 4]], k = 2
Output: [[3, 3], [-2, 4]]     # [[-2, 4], [3, 3]] is also accepted

Constraints

1 ≤ k ≤ length of points ≤ 10⁴
-10⁴ ≤ xi, yi ≤ 10⁴
*/

package PriorityQueue.KClosestPointsToOrigin;

import java.util.*;

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        return new int[0][]; // TODO
    }
}
