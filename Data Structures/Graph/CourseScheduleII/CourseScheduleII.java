// LeetCode 210 - Course Schedule II
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
There are numCourses courses, labeled 0 to numCourses - 1. You're given prerequisites, where prerequisites[i] = [a, b] means you must take course b before course a.

Return an order in which you can take all the courses. If there are several valid orders, return any one. If it's impossible to finish all of them, return an empty array.

Examples

Input:  numCourses = 2, prerequisites = [[1, 0]]
Output: [0, 1]

Input:  numCourses = 4, prerequisites = [[1, 0], [2, 0], [3, 1], [3, 2]]
Output: [0, 2, 1, 3]  # [0, 1, 2, 3] is also correct

Input:  numCourses = 1, prerequisites = []
Output: [0]

Constraints

1 ≤ numCourses ≤ 2000
0 ≤ length of prerequisites ≤ numCourses * (numCourses - 1)
prerequisites[i].length == 2
0 ≤ a, b < numCourses
a != b
All prerequisite pairs are distinct.
*/

package Graph.CourseScheduleII;

import java.util.*;

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        return new int[0]; // TODO
    }
}
