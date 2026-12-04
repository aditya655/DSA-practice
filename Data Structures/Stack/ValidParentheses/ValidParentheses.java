// LeetCode 20 - Valid Parentheses
// Category: Stack
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given a string s containing only the characters '(', ')', '{', '}', '[' and ']', determine whether it is valid.

A string is valid if:
1. Every open bracket is closed by the same type of bracket.
2. Open brackets are closed in the correct order.
3. Every close bracket has a matching open bracket.

Examples

Input:  s = "()"
Output: true

Input:  s = "()[]{}"
Output: true

Input:  s = "(]"
Output: false

Input:  s = "([])"
Output: true

Input:  s = "([)]"
Output: false

Constraints

1 ≤ length of s ≤ 10⁴
s contains only the characters ()[]{}.
*/

package Stack.ValidParentheses;

import java.util.*;

class Solution {
    public boolean isValid(String s) {
        HashMap<Character,Character> pairs = new HashMap<>();
        pairs.put(')','(');
        pairs.put(']','['); 
        pairs.put('}','{');

        Deque<Character> stack = new ArrayDeque<>();
        for(char c: s.toCharArray()){
            if(pairs.containsKey(c)){
                if(stack.isEmpty()) return false;
                char top = stack.pop();
                if(top != pairs.get(c)) return false;
            }
            else{
                stack.push(c);
            }
        }
        return stack.isEmpty(); 
    }
}
