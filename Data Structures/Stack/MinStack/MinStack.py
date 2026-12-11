"""
LeetCode 155 - Min Stack
Category: Stack

Design a stack that supports push, pop, top, and getting the minimum element, all in O(1) time.

Implement the MinStack class:
- MinStack(): initializes the stack.
- void push(int val): pushes val onto the stack.
- void pop(): removes the top element.
- int top(): returns the top element.
- int getMin(): returns the smallest element currently in the stack.

Example

Input:  ["MinStack", "push", "push", "push", "getMin", "pop", "top", "getMin"]
        [[], [-2], [0], [-3], [], [], [], []]
Output: [null, null, null, null, -3, null, 0, -2]

Explanation:
push -2, push 0, push -3
getMin() -> -3
pop()             # removes -3
top()    -> 0
getMin() -> -2

Constraints

-2³¹ ≤ val ≤ 2³¹ - 1
pop, top and getMin are only called when the stack is non-empty.
At most 3 * 10⁴ calls in total.
"""
from typing import List, Optional


class MinStack:
    
  
    def __init__(self):
        self.stack = []

    def push(self, val: int) -> None:
       if not self.stack: self.stack.append((val,val))
       else: 
        current_min = self.stack[-1][-1]
        self.stack.append((val,min(val,current_min)))
               
    def pop(self) -> None:
        self.stack.pop()

    def top(self) -> int:
         return self.stack.peek[-1][0]

    def getMin(self) -> int:
        return self.stack.peek[-1][1] 
