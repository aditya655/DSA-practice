"""
LeetCode 208 - Implement Trie (Prefix Tree)
Category: Trie

A trie (pronounced "try"), or prefix tree, is a tree that stores strings so you can quickly look them up by prefix. It's used for things like autocomplete and spell checking.

Implement the Trie class:
- Trie(): initializes the trie.
- void insert(String word): inserts word into the trie.
- boolean search(String word): returns true if word was inserted before, false otherwise.
- boolean startsWith(String prefix): returns true if some previously inserted word starts with prefix.

Example

Input:  ["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
        [[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
Output: [null, null, true, false, true, null, true]

Constraints

1 ≤ length of word, prefix ≤ 2000
word and prefix contain only lowercase English letters.
At most 3 * 10⁴ calls in total.
"""
from typing import List, Optional


class Trie:
    def __init__(self):
        pass

    def insert(self, word: str) -> None:
        pass

    def search(self, word: str) -> bool:
        pass

    def startsWith(self, prefix: str) -> bool:
        pass
