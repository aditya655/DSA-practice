// LeetCode 752 - Open the Lock
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You have a lock with 4 circular wheels, each showing a digit '0' to '9'. Each wheel can turn one step forward or back and wraps around ('9' -> '0', '0' -> '9'). Each move turns one wheel by one step.

The lock starts at "0000". You're given a list of deadends: if the lock ever shows one of these codes, it jams and you can't turn it anymore.

Given a target code, return the minimum number of moves to open the lock, or -1 if it's impossible.

Examples

Input:  deadends = ["0201", "0101", "0102", "1212", "2002"], target = "0202"
Output: 6
# "0000" -> "1000" -> "1100" -> "1200" -> "1201" -> "1202" -> "0202"
# A sequence like "0000" -> "0001" -> "0002" -> "0102" -> "0202" isn't allowed because it hits deadend "0102".

Input:  deadends = ["8888"], target = "0009"
Output: 1             # turn the last wheel back once: "0000" -> "0009"

Input:  deadends = ["8887", "8889", "8878", "8898", "8788", "8988", "7888", "9888"], target = "8888"
Output: -1

Constraints

1 ≤ length of deadends ≤ 500
deadends[i].length == 4
target.length == 4
target is not in deadends.
target and deadends[i] contain only digits.
*/

package Graph.OpenTheLock;

import java.util.*;

class Solution {
    public int openLock(String[] deadends, String target) {
        return 0; // TODO
    }
}
