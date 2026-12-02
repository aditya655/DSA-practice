"""
LeetCode 211 - Design Add and Search Words Data Structure
Category: Trie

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
"""
from typing import List, Optional


class WordDictionary:
    def __init__(self):
        pass

    def addWord(self, word: str) -> None:
        pass

    def search(self, word: str) -> bool:
        pass
