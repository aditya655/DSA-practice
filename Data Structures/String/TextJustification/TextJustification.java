// LeetCode 68 - Text Justification
// Category: String
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an array of words and a width maxWidth, lay the words out as fully justified text: each line has exactly maxWidth characters and is aligned to both the left and right edges.

Rules:
- Pack as many words as fit on each line (greedy), with at least one space between words.
- Spread extra spaces as evenly as possible between the words on a line. If they don't divide evenly, the gaps on the left get more spaces than the gaps on the right.
- A line with only one word is left-justified (padded with spaces on the right).
- The last line is left-justified: single spaces between words, then pad the end with spaces.

Each word is non-empty, made of non-space characters, and no longer than maxWidth.

Example

Input:  words = ["This", "is", "an", "example", "of", "text", "justification."], maxWidth = 16
Output:
[
   "This    is    an",
   "example  of text",
   "justification.  "
]

Example

Input:  words = ["What", "must", "be", "acknowledgment", "shall", "be"], maxWidth = 16
Output:
[
  "What   must   be",
  "acknowledgment  ",
  "shall be        "
]

Constraints

1 ≤ length of words ≤ 300
1 ≤ length of words[i] ≤ 20
words[i] contains only English letters and symbols.
1 ≤ maxWidth ≤ 100
length of words[i] ≤ maxWidth
*/

package String.TextJustification;

import java.util.*;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        return new ArrayList<>(); // TODO
    }
}
