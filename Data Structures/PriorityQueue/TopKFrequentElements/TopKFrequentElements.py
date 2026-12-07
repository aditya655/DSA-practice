"""
LeetCode 347 - Top K Frequent Elements
Category: PriorityQueue

Given an integer array nums and an integer k, return the k values that appear most often. You can return them in any order.

The answer is guaranteed to be unique.

Examples

Input:  nums = [1, 1, 1, 2, 2, 3], k = 2
Output: [1, 2]

Input:  nums = [1], k = 1
Output: [1]

Constraints

1 ≤ length of nums ≤ 10⁵
-10⁴ ≤ nums[i] ≤ 10⁴
k is in the range [1, number of distinct values in nums].
The answer is unique.

Follow-up: your algorithm's time complexity must be better than O(n log n).
"""
from typing import List, Optional
import heapq


class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        count = {}
        minHeap = []

        for num in nums:
           count[num] = count.get(num,0) + 1
        for num,freq in count.items():
            heapq.heappush(minHeap, (freq,num))
            if len(minHeap) > k:
               heapq.heappop(minHeap)
        return [num for freq, num in minHeap]
    
