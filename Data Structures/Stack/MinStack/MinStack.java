// LeetCode 155 - Min Stack
// Category: Stack
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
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
*/

package Stack.MinStack;

import java.util.*;

class MinStack {
    private Deque<int[]> stack = new ArrayDeque<>();
        
    public MinStack() {
       
    }

    public void push(int val) {
        if(stack.isEmpty()) stack.push(new int[]{val,val});
        else {
            int currentMin = stack.peek()[1];
            stack.push(new int[]{val,Math.min(val,currentMin)});
        }
    }

    public void pop() {
        stack.pop();
        
    }

    public int top() {
        return stack.peek()[0]; 
    }

    public int getMin() {
        return stack.peek()[1]; 
    }
}
