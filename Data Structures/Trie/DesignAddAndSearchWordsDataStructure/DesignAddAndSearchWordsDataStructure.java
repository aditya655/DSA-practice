// LeetCode 211 - Design Add and Search Words Data Structure
// Category: Trie
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Design a data structure that lets you add words and check whether a string matches any word added so far.

Implement the WordDictionary class:
- WordDictionary(): initializes the object.
- void addWord(String word): adds word to the data structure.
- boolean search(String word): returns true if any stored word matches word. word may contain dots '.', and a dot matches any single letter.

Example

Input:  ["WordDictionary", "addWord", "addWord", "addWord", "search", "search", "search", "search"]
        [[], ["bad"], ["dad"], ["mad"], ["pad"], ["bad"], [".ad"], ["b.."]]
Output: [null, null, null, null, false, true, true, true]

Constraints

1 ≤ length of word ≤ 25
word in addWord contains only lowercase English letters.
word in search contains '.' or lowercase English letters.
Each search query has at most 2 dots.
At most 10⁴ calls to addWord and search.
*/

package Trie.DesignAddAndSearchWordsDataStructure;

import java.util.*;

class WordDictionary {
    public WordDictionary() {
        // TODO
    }

    public void addWord(String word) {
        // TODO
    }

    public boolean search(String word) {
        return false; // TODO
    }
}
