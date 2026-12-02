// LeetCode 953 - Verifying an Alien Dictionary
// Category: String
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
An alien language uses the same lowercase English letters, but in a different alphabet order. You're given that order as a string (a permutation of the 26 letters) and a list of words.

Return true if the words are sorted in dictionary (lexicographic) order according to the alien alphabet.

As in a normal dictionary, a word that is a prefix of another comes first ("app" before "apple").

Examples

Input:  words = ["hello", "leetcode"], order = "hlabcdefgijkmnopqrstuvwxyz"
Output: true          # 'h' comes before 'l' in this alphabet

Input:  words = ["word", "world", "row"], order = "worldabcefghijkmnpqstuvxyz"
Output: false         # 'd' comes after 'l', so "word" > "world"

Input:  words = ["apple", "app"], order = "abcdefghijklmnopqrstuvwxyz"
Output: false         # "app" should come before "apple"

Constraints

1 ≤ length of words ≤ 100
1 ≤ length of words[i] ≤ 20
length of order = 26
All characters are lowercase English letters.
*/

package String.VerifyingAnAlienDictionary;

import java.util.*;

class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        return false; // TODO
    }
}
