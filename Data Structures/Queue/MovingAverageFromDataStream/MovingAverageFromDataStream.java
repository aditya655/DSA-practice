// LeetCode 346 - Moving Average from Data Stream
// Category: Queue
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given a stream of integers and a window size, calculate the average of the last size values seen (or of all values, if fewer than size have arrived).

Implement the MovingAverage class:
- MovingAverage(int size): initializes the object with the window size.
- double next(int val): adds val to the stream and returns the average of the last size values.

Example

Input:  ["MovingAverage", "next", "next", "next", "next"]
        [[3], [1], [10], [3], [5]]
Output: [null, 1.0, 5.5, 4.66667, 6.0]

Explanation:
next(1)  -> 1.0                  # 1 / 1
next(10) -> 5.5                  # (1 + 10) / 2
next(3)  -> 4.66667              # (1 + 10 + 3) / 3
next(5)  -> 6.0                  # (10 + 3 + 5) / 3

Constraints

1 ≤ size ≤ 1000
-10⁵ ≤ val ≤ 10⁵
At most 10⁴ calls to next.
*/

package Queue.MovingAverageFromDataStream;

import java.util.*;

class MovingAverage {
    public MovingAverage(int size) {
        // TODO
    }

    public double next(int val) {
        return 0.0; // TODO
    }
}
