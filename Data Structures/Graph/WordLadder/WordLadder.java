// LeetCode 127 - Word Ladder
// Category: Graph
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
A transformation sequence from beginWord to endWord using a dictionary wordList is a sequence beginWord -> s1 -> s2 -> ... -> sk where:
- Each neighboring pair of words differs by exactly one letter.
- Every si (for 1 ≤ i ≤ k) is in wordList. beginWord doesn't have to be in wordList.
- sk == endWord.

Return the number of words in the SHORTEST transformation sequence from beginWord to endWord, or 0 if no such sequence exists.

Examples

Input:  beginWord = "hit", endWord = "cog", wordList = ["hot", "dot", "dog", "lot", "log", "cog"]
Output: 5             # "hit" -> "hot" -> "dot" -> "dog" -> "cog"

Input:  beginWord = "hit", endWord = "cog", wordList = ["hot", "dot", "dog", "lot", "log"]
Output: 0             # "cog" isn't in wordList

Constraints

1 ≤ length of beginWord ≤ 10
length of endWord == length of beginWord
1 ≤ length of wordList ≤ 5000
length of wordList[i] == length of beginWord
All words are lowercase English letters.
beginWord != endWord
All words in wordList are unique.
*/

package Graph.WordLadder;

import java.util.*;

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        return 0; // TODO
    }
}
