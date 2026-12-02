// LeetCode 97 - Interleaving String
// Category: DynamicProgramming
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given strings s1, s2 and s3, return true if s3 is an interleaving of s1 and s2.

An interleaving of s1 and s2 is formed by splitting each of them into pieces and then alternating the pieces, keeping each string's characters in their original order:
s1 = a1 + a2 + ... ,  s2 = b1 + b2 + ...
interleaving = a1 + b1 + a2 + b2 + ...   or   b1 + a1 + b2 + a2 + ...
The number of pieces from s1 and s2 can differ by at most one.

Examples

Input:  s1 = "aabcc", s2 = "dbbca", s3 = "aadbbcbcac"
Output: true

Input:  s1 = "aabcc", s2 = "dbbca", s3 = "aadbbbaccc"
Output: false

Input:  s1 = "", s2 = "", s3 = ""
Output: true

Constraints

0 ≤ length of s1, s2 ≤ 100
0 ≤ length of s3 ≤ 200
s1, s2 and s3 contain only lowercase English letters.

Follow-up: can you solve it using only O(length of s2) extra memory?
*/

package DynamicProgramming.InterleavingString;

import java.util.*;

class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        return false; // TODO
    }
}
