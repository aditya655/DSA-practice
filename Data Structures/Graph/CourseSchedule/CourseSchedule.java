// LeetCode 207 - Course Schedule
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
There are numCourses courses, labeled 0 to numCourses - 1. You're given prerequisites, where prerequisites[i] = [a, b] means you must take course b before course a.

Return true if it's possible to finish all the courses, otherwise false.

Examples

Input:  numCourses = 2, prerequisites = [[1, 0]]
Output: true          # take 0, then 1

Input:  numCourses = 2, prerequisites = [[1, 0], [0, 1]]
Output: false         # each course requires the other

Constraints

1 ≤ numCourses ≤ 2000
0 ≤ length of prerequisites ≤ 5000
prerequisites[i].length == 2
0 ≤ a, b < numCourses
All prerequisite pairs are unique.
*/

package Graph.CourseSchedule;

import java.util.*;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        return false; // TODO
    }
}
