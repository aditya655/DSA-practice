// LeetCode 277 - Find the Celebrity
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're at a party with n people labeled 0 to n - 1. There may be one celebrity among them: someone whom all the other n - 1 people know, but who knows none of them.

You can only ask questions of the form "Does A know B?" by calling the helper knows(a, b). Find the celebrity using as few questions as possible (asymptotically).

Return the celebrity's label if there is one, otherwise -1. There is at most one celebrity.

(In the examples, graph[i][j] = 1 means person i knows person j. You don't get graph directly; you can only call knows.)

Examples

Input:  graph = [[1, 1, 0],
                 [0, 1, 0],
                 [1, 1, 1]]
Output: 1             # persons 0 and 2 both know 1, and 1 knows nobody else

Input:  graph = [[1, 0, 1],
                 [1, 1, 0],
                 [0, 1, 1]]
Output: -1

Constraints

n == graph.length == graph[i].length
2 ≤ n ≤ 100
graph[i][j] is 0 or 1.
graph[i][i] == 1

Follow-up: knows can be called at most 3 * n times. Can you find a solution that stays within that limit?
*/

package Graph.FindTheCelebrity;

import java.util.*;
import Common.Relation;

class Solution extends Relation {
    public int findCelebrity(int n) {
        return 0; // TODO
    }
}
