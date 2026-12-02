// LeetCode 622 - Design Circular Queue
// Category: Queue
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Design a circular queue: a fixed-size FIFO queue where the last slot wraps around to the first, so freed-up space at the front can be reused.

Implement the MyCircularQueue class:
- MyCircularQueue(k): initializes the queue with capacity k.
- int Front(): returns the front item, or -1 if the queue is empty.
- int Rear(): returns the last item, or -1 if the queue is empty.
- boolean enQueue(int value): inserts value. Returns true if it worked, false if the queue is full.
- boolean deQueue(): removes the front item. Returns true if it worked, false if the queue is empty.
- boolean isEmpty(): returns whether the queue is empty.
- boolean isFull(): returns whether the queue is full.

Don't use a built-in queue data structure.

Example

Input:  ["MyCircularQueue", "enQueue", "enQueue", "enQueue", "enQueue", "Rear", "isFull", "deQueue", "enQueue", "Rear"]
        [[3], [1], [2], [3], [4], [], [], [], [4], []]
Output: [null, true, true, true, false, 3, true, true, true, 4]

Constraints

1 ≤ k ≤ 1000
0 ≤ value ≤ 1000
At most 3000 calls in total.
*/

package Queue.DesignCircularQueue;

import java.util.*;

class MyCircularQueue {
    public MyCircularQueue(int k) {
        // TODO
    }

    public boolean enQueue(int value) {
        return false; // TODO
    }

    public boolean deQueue() {
        return false; // TODO
    }

    public int Front() {
        return 0; // TODO
    }

    public int Rear() {
        return 0; // TODO
    }

    public boolean isEmpty() {
        return false; // TODO
    }

    public boolean isFull() {
        return false; // TODO
    }
}
