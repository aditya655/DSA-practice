// LeetCode 22 - Generate Parentheses
// Category: Backtracking
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given n pairs of parentheses, return every combination of well-formed (balanced) parentheses.

Examples

Input:  n = 3
Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]

Input:  n = 1
Output: ["()"]

Constraints

1 ≤ n ≤ 8
*/

package Backtracking.GenerateParentheses;

import java.util.*;

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> output = new ArrayList<>();
        backtrack("",0,0,n,output);
        return output; 
    }

    public void backtrack(String current, int open, int close, int n, List<String> output){
        if(close == n){
            output.add(current);
            return;
        }

        if(open < n) backtrack(current + "(", open + 1, close, n, output);

        if(close < open) backtrack(current + ")", open, close + 1, n, output);
    }


}
