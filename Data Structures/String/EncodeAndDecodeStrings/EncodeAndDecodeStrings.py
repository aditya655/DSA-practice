"""
LeetCode 271 - Encode and Decode Strings
Category: String

Design an algorithm to turn a list of strings into a single string, and to turn that single string back into the original list.

Implement two methods:
- encode(strs): takes a list of strings and returns one encoded string.
- decode(s): takes the encoded string and returns the original list of strings, exactly as it was.

The strings can contain any of the 256 ASCII characters, so you can't rely on picking a "safe" separator character that never shows up.
Don't use built-in serialization (like eval or a JSON library) write the scheme yourself.

Examples

Input:  ["Hello", "World"]
Output: ["Hello", "World"]      # decode(encode(input)) gives back the input

Input:  [""]
Output: [""]

Constraints

0 ≤ length of strs ≤ 200
0 ≤ length of strs[i] ≤ 200
strs[i] contains any of the 256 valid ASCII characters.

Follow-up: can you make your scheme work for any possible set of characters?
"""
from typing import List, Optional


class Codec:
    def __init__(self):
        pass

    def encode(self, strs: List[str]) -> str:
        s = ""
        for str in strs:
           s.append(str.length()).append('#').append(str)
        return s

    def decode(self, s: str) -> List[str]:
        strs = []
        i = 0
        while i < len(s):
            hash = s.index('#',i)
            length = int(s[i:hash])
            start = hash + 1
            end = start + length
            strs.append(s[start:end])
            i = end
        return strs
