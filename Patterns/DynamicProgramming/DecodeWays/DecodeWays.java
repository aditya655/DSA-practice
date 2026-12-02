// LeetCode 91 - Decode Ways
// Category: DynamicProgramming
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
A message of letters was encoded into digits using the mapping:
'A' -> "1", 'B' -> "2", ..., 'Z' -> "26"

To decode it, the digits must be grouped and mapped back to letters. A string can often be decoded in more than one way. For example, "11106" can be split as:
- (1, 1, 10, 6) -> "AAJF"
- (11, 10, 6)   -> "KJF"
The split (1, 11, 06) is invalid, because "06" isn't a valid code ("6" is, but "06" isn't).

Given a string s of digits, return the number of ways to decode it. If it can't be decoded at all, return 0.

The answer is guaranteed to fit in a 32-bit integer.

Examples

Input:  s = "12"
Output: 2             # "AB" (1 2) or "L" (12)

Input:  s = "226"
Output: 3             # "BZ" (2 26), "VF" (22 6), or "BBF" (2 2 6)

Input:  s = "06"
Output: 0             # "06" has a leading zero, so it isn't valid

Constraints

1 ≤ length of s ≤ 100
s contains only digits and may contain leading zero(s).
*/

package DynamicProgramming.DecodeWays;

import java.util.*;

class Solution {
    public int numDecodings(String s) {
        return 0; // TODO
    }
}
