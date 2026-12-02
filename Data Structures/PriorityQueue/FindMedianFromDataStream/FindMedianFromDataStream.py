"""
LeetCode 295 - Find Median from Data Stream
Category: PriorityQueue

The median is the middle value of a sorted list. If the list has an even number of values, the median is the average of the two middle values.
- For [2, 3, 4], the median is 3.
- For [2, 3], the median is (2 + 3) / 2 = 2.5.

Implement the MedianFinder class:
- MedianFinder(): initializes the object.
- void addNum(int num): adds num from the data stream.
- double findMedian(): returns the median of all numbers added so far. Answers within 10⁻⁵ of the true value are accepted.

Example

Input:  ["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]
        [[], [1], [2], [], [3], []]
Output: [null, null, null, 1.5, null, 2.0]

Constraints

-10⁵ ≤ num ≤ 10⁵
findMedian is only called after at least one number has been added.
At most 5 * 10⁴ calls to addNum and findMedian in total.

Follow-up:
- If every number in the stream is in [0, 100], how would you optimize?
- If 99% of the numbers are in [0, 100], how would you optimize?
"""
from typing import List, Optional


class MedianFinder:
    def __init__(self):
        pass

    def addNum(self, num: int) -> None:
        pass

    def findMedian(self) -> float:
        pass
