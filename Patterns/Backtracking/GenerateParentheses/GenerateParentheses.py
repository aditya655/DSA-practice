"""
LeetCode 22 - Generate Parentheses
Category: Backtracking

Given n pairs of parentheses, return every combination of well-formed (balanced) parentheses.

Examples

Input:  n = 3
Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]

Input:  n = 1
Output: ["()"]

Constraints

1 ≤ n ≤ 8
"""
from typing import List, Optional


class Solution:
    def generateParenthesis(self, n: int) -> List[str]:
        output = []
        self.backtrack("",0,0,n,output)
        return output 
    

    def backtrack(self, current:str, open_count:int, close_count:int, n:int, output:List[str]) -> None:
        if close_count == n:
            output.append(current)
            return
        

        if open_count < n: self.backtrack(current + "(", open_count + 1, close_count, n, output)

        if close_count < open_count: self.backtrack(current + ")", open_count, close_count + 1, n, output)
    
