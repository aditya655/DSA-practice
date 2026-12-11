// LeetCode 150 - Evaluate Reverse Polish Notation
// Category: Stack
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an array of strings tokens that represents an arithmetic expression in Reverse Polish Notation (postfix: operators come after their operands). Evaluate it and return the integer result.

- The operators are '+', '-', '*' and '/'.
- Each operand is an integer or the result of another expression.
- Division between two integers truncates toward zero.
- There is no division by zero.
- The input is always a valid RPN expression, and every intermediate result fits in a 32-bit integer.

Examples

Input:  tokens = ["2", "1", "+", "3", "*"]
Output: 9             # ((2 + 1) * 3)

Input:  tokens = ["4", "13", "5", "/", "+"]
Output: 6             # (4 + (13 / 5)) = 4 + 2

Input:  tokens = ["10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"]
Output: 22

Constraints

1 ≤ length of tokens ≤ 10⁴
tokens[i] is an operator ("+", "-", "*", "/") or an integer in the range [-200, 200].
*/

package Stack.EvaluateReversePolishNotation;

import java.util.*;

class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        
        for(String token: tokens){
            switch(token){
                case"+":{
                    int b = stack.pop(), a = stack.pop();
                    stack.push(a+b);
                    break;
                }

                case"-":{
                    int b = stack.pop(), a = stack.pop();
                    stack.push(a-b);
                    break;
                }

                case"*":{
                    int b = stack.pop(), a = stack.pop();
                    stack.push(a*b);
                    break;
                }

                case"/":{
                    int b = stack.pop(), a = stack.pop();
                    stack.push(a/b);
                    break;
                }

                default:
                    stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop(); 
    }
}
