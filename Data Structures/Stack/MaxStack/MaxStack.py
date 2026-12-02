"""
LeetCode 716 - Max Stack
Category: Stack

Design a stack that supports the usual stack operations plus finding and removing the maximum element.

Implement the MaxStack class:
- MaxStack(): initializes an empty stack.
- void push(int x): pushes x onto the stack.
- int pop(): removes the top element and returns it.
- int top(): returns the top element without removing it.
- int peekMax(): returns the largest element without removing it.
- int popMax(): returns the largest element and removes it. If there's more than one maximum, remove only the one closest to the top.

top() must run in O(1), and each of the other calls in O(log n).

Example

Input:  ["MaxStack", "push", "push", "push", "top", "popMax", "top", "peekMax", "pop", "top"]
        [[], [5], [1], [5], [], [], [], [], [], []]
Output: [null, null, null, null, 5, 5, 1, 5, 1, 5]

Explanation:
push 5, push 1, push 5     # stack (bottom to top): [5, 1, 5]
top()     -> 5
popMax()  -> 5             # removes the top 5 (closest to top); stack: [5, 1]
top()     -> 1
peekMax() -> 5
pop()     -> 1             # stack: [5]
top()     -> 5

Constraints

-10⁷ ≤ x ≤ 10⁷
At most 10⁵ calls in total.
pop, top, peekMax and popMax are only called when the stack is non-empty.
"""
from typing import List, Optional


class MaxStack:
    def __init__(self):
        pass

    def push(self, x: int) -> None:
        pass

    def pop(self) -> int:
        pass

    def top(self) -> int:
        pass

    def peekMax(self) -> int:
        pass

    def popMax(self) -> int:
        pass
