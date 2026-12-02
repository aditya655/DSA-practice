// LeetCode 212 - Word Search II
// Category: Trie
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an m x n board of letters and a list of words, return every word from the list that can be found on the board.

A word is formed from letters in sequentially adjacent cells (horizontal or vertical neighbors). The same cell can't be used more than once in one word.

Examples

Input:  board = [["o","a","a","n"],
                 ["e","t","a","e"],
                 ["i","h","k","r"],
                 ["i","f","l","v"]],
        words = ["oath", "pea", "eat", "rain"]
Output: ["eat", "oath"]

Input:  board = [["a","b"],
                 ["c","d"]],
        words = ["abcb"]
Output: []

Constraints

1 ≤ m, n ≤ 12
board[i][j] is a lowercase English letter.
1 ≤ length of words ≤ 3 * 10⁴
1 ≤ length of words[i] ≤ 10
words[i] contains only lowercase English letters.
All the strings in words are unique.
*/

package Trie.WordSearchII;

import java.util.*;

class Solution {
    public List<String> findWords(char[][] board, String[] words) {
        return new ArrayList<>(); // TODO
    }
}
