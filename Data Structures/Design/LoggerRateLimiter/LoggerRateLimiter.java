// LeetCode 359 - Logger Rate Limiter
// Category: Design
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Design a logger that receives a stream of messages with timestamps. Each unique message may be printed at most once every 10 seconds: if a message is printed at time t, the same message can't be printed again until time t + 10 or later.

Messages arrive in chronological order (timestamps never decrease). Several messages can arrive at the same timestamp.

Implement the Logger class:
- Logger(): initializes the logger.
- boolean shouldPrintMessage(int timestamp, String message): returns true if message should be printed at timestamp, otherwise false.

Example

Input:  ["Logger", "shouldPrintMessage", "shouldPrintMessage", "shouldPrintMessage", "shouldPrintMessage", "shouldPrintMessage", "shouldPrintMessage"]
        [[], [1, "foo"], [2, "bar"], [3, "foo"], [8, "bar"], [10, "foo"], [11, "foo"]]
Output: [null, true, true, false, false, false, true]

Explanation:
(1, "foo")  -> true     # next allowed time for "foo" is 11
(2, "bar")  -> true     # next allowed time for "bar" is 12
(3, "foo")  -> false
(8, "bar")  -> false
(10, "foo") -> false
(11, "foo") -> true     # next allowed time for "foo" is 21

Constraints

0 ≤ timestamp ≤ 10⁹
Timestamps arrive in non-decreasing order.
1 ≤ length of message ≤ 30
At most 10⁴ calls to shouldPrintMessage.
*/

package Design.LoggerRateLimiter;

import java.util.*;

class Logger {
    public Logger() {
        // TODO
    }

    public boolean shouldPrintMessage(int timestamp, String message) {
        return false; // TODO
    }
}
