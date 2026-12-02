// LeetCode 10 - Regular Expression Matching
// Category: DynamicProgramming
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an input string s and a pattern p, implement regular expression matching with support for '.' and '*':
- '.' matches any single character.
- '*' matches zero or more of the element right before it.

The match must cover the ENTIRE input string, not just part of it.

Examples

Input:  s = "aa", p = "a"
Output: false         # "a" doesn't match all of "aa"

Input:  s = "aa", p = "a*"
Output: true          # '*' allows 'a' to repeat

Input:  s = "ab", p = ".*"
Output: true          # ".*" means zero or more of any character

Constraints

1 ≤ length of s ≤ 20
1 ≤ length of p ≤ 20
s contains only lowercase English letters.
p contains only lowercase English letters, '.', and '*'.
Every '*' has a valid character before it to match.
*/

package DynamicProgramming.RegularExpressionMatching;

import java.util.*;

class Solution {
    public boolean isMatch(String s, String p) {
        return false; // TODO
    }
}
