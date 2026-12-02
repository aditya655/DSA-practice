"""
LeetCode 232 - Implement Queue using Stacks
Category: Queue

Implement a first-in, first-out (FIFO) queue using only two stacks.

Implement the MyQueue class:
- void push(int x): adds x to the back of the queue.
- int pop(): removes the element at the front of the queue and returns it.
- int peek(): returns the element at the front of the queue.
- boolean empty(): returns true if the queue is empty, false otherwise.

You may only use standard stack operations: push to top, peek/pop from top, size, and is empty.

Example

Input:  ["MyQueue", "push", "push", "peek", "pop", "empty"]
        [[], [1], [2], [], [], []]
Output: [null, null, null, 1, 1, false]

Constraints

1 ≤ x ≤ 9
At most 100 calls to push, pop, peek and empty.
All calls to pop and peek are valid (the queue isn't empty).

Follow-up: can you make every operation amortized O(1)? That means n operations take O(n) time in total, even if one of them takes longer.
"""
from typing import List, Optional


class MyQueue:
    def __init__(self):
        pass

    def push(self, x: int) -> None:
        pass

    def pop(self) -> int:
        pass

    def peek(self) -> int:
        pass

    def empty(self) -> bool:
        pass
