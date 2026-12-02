// LeetCode 380 - Insert Delete GetRandom O(1)
// Category: Design
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Implement the RandomizedSet class:
- RandomizedSet(): initializes the object.
- boolean insert(int val): inserts val if it isn't already present. Returns true if it was inserted, false if it was already there.
- boolean remove(int val): removes val if present. Returns true if it was removed, false if it wasn't there.
- int getRandom(): returns a random element from the current set. Every element must have the same chance of being returned. It's guaranteed at least one element exists when this is called.

Every function must run in O(1) average time.

Example

Input:  ["RandomizedSet", "insert", "remove", "insert", "getRandom", "remove", "insert", "getRandom"]
        [[], [1], [2], [2], [], [1], [2], []]
Output: [null, true, false, true, 2, true, false, 2]

Explanation:
insert(1)   -> true
remove(2)   -> false       # 2 isn't in the set
insert(2)   -> true        # set: {1, 2}
getRandom() -> 1 or 2, each with probability 1/2
remove(1)   -> true        # set: {2}
insert(2)   -> false       # 2 is already there
getRandom() -> 2

Constraints

-2³¹ ≤ val ≤ 2³¹ - 1
At most 2 * 10⁵ calls in total.
getRandom is only called when the set is non-empty.
*/

package Design.InsertDeleteGetRandomO1;

import java.util.*;

class RandomizedSet {
    public RandomizedSet() {
        // TODO
    }

    public boolean insert(int val) {
        return false; // TODO
    }

    public boolean remove(int val) {
        return false; // TODO
    }

    public int getRandom() {
        return 0; // TODO
    }
}
