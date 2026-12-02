// LeetCode 818 - Race Car
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Your car starts at position 0 with speed +1 on an infinite number line (it can go into negative positions). It drives automatically according to a sequence of instructions, 'A' (accelerate) and 'R' (reverse):
- 'A': position += speed, then speed *= 2.
- 'R': if speed is positive, speed = -1; otherwise speed = 1. Position doesn't change.

For example, after "AAR" the car goes through positions 0 -> 1 -> 3 -> 3 and speeds 1 -> 2 -> 4 -> -1.

Given a target position, return the length of the shortest instruction sequence that gets the car there.

Examples

Input:  target = 3
Output: 2             # "AA": position 0 -> 1 -> 3

Input:  target = 6
Output: 5             # "AAARA": position 0 -> 1 -> 3 -> 7 -> 7 -> 6

Constraints

1 ≤ target ≤ 10⁴
*/

package Graph.RaceCar;

import java.util.*;

class Solution {
    public int racecar(int target) {
        return 0; // TODO
    }
}
