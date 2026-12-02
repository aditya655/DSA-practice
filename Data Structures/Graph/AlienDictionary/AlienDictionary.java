// LeetCode 269 - Alien Dictionary
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
There's an alien language that uses English lowercase letters, but in an unknown order.

You're given a list of words from the alien dictionary, and it's claimed they're sorted lexicographically by the rules of the alien language.

Return a string of the unique letters in the language, sorted by the alien order. If the claim is wrong (no order could produce this sorting), return "". If several orders are possible, return any of them.

Rules for comparing words: compare letter by letter, and the first differing letter decides. If one word is a prefix of the other, the shorter one comes first.

Examples

Input:  words = ["wrt", "wrf", "er", "ett", "rftt"]
Output: "wertf"

Input:  words = ["z", "x"]
Output: "zx"

Input:  words = ["z", "x", "z"]
Output: ""            # z < x and x < z can't both be true

Constraints

1 ≤ length of words ≤ 100
1 ≤ length of words[i] ≤ 100
words[i] contains only lowercase English letters.
*/

package Graph.AlienDictionary;

import java.util.*;

class Solution {
    public String alienOrder(String[] words) {
        return ""; // TODO
    }
}
