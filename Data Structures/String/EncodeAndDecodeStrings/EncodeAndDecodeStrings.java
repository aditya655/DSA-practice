// LeetCode 271 - Encode and Decode Strings
// Category: String
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Design an algorithm to turn a list of strings into a single string, and to turn that single string back into the original list.

Implement two methods:
- encode(strs): takes a list of strings and returns one encoded string.
- decode(s): takes the encoded string and returns the original list of strings, exactly as it was.

The strings can contain any of the 256 ASCII characters, so you can't rely on picking a "safe" separator character that never shows up.
Don't use built-in serialization (like eval or a JSON library); write the scheme yourself.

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
*/

package String.EncodeAndDecodeStrings;

import java.util.*;

class Codec {
    public Codec() {
        // TODO
    }

    public String encode(List<String> strs) {
        return ""; // TODO
    }

    public List<String> decode(String s) {
        return new ArrayList<>(); // TODO
    }
}
