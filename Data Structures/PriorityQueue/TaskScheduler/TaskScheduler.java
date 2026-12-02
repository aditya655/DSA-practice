// LeetCode 621 - Task Scheduler
// Category: PriorityQueue
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an array of CPU tasks, each labeled with a letter A to Z, and a cooling interval n. Each CPU interval can either run one task or be idle. Tasks can run in any order, but two tasks with the same label must be at least n intervals apart.

Return the minimum number of CPU intervals needed to finish all the tasks.

Examples

Input:  tasks = ["A", "A", "A", "B", "B", "B"], n = 2
Output: 8
# A -> B -> idle -> A -> B -> idle -> A -> B

Input:  tasks = ["A", "C", "A", "B", "D", "B"], n = 1
Output: 6
# A -> B -> C -> D -> A -> B

Input:  tasks = ["A", "A", "A", "B", "B", "B"], n = 3
Output: 10
# A -> B -> idle -> idle -> A -> B -> idle -> idle -> A -> B

Constraints

1 ≤ length of tasks ≤ 10⁴
tasks[i] is an uppercase English letter.
0 ≤ n ≤ 100
*/

package PriorityQueue.TaskScheduler;

import java.util.*;

class Solution {
    public int leastInterval(char[] tasks, int n) {
        return 0; // TODO
    }
}
