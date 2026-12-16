"""
LeetCode 981 - Time Based Key-Value Store
Category: SortingAndSearching

Design a time-based key-value store that can hold several values for the same key at different timestamps, and look up a key's value as of a given timestamp.

Implement the TimeMap class:
- TimeMap(): initializes the object.
- void set(String key, String value, int timestamp): stores key with value at the given timestamp.
- String get(String key, int timestamp): returns a value such that set was called earlier with timestamp_prev ≤ timestamp. If there are several such values, return the one with the largest timestamp_prev. If there are none, return "".

Example

Input:  ["TimeMap", "set", "get", "get", "set", "get", "get"]
        [[], ["foo", "bar", 1], ["foo", 1], ["foo", 3], ["foo", "bar2", 4], ["foo", 4], ["foo", 5]]
Output: [null, null, "bar", "bar", null, "bar2", "bar2"]

Explanation:
set("foo", "bar", 1)
get("foo", 1)  -> "bar"
get("foo", 3)  -> "bar"     # no value at 3 or 2, so use the one at 1
set("foo", "bar2", 4)
get("foo", 4)  -> "bar2"
get("foo", 5)  -> "bar2"

Constraints

1 ≤ length of key, value ≤ 100
key and value contain lowercase English letters and digits.
1 ≤ timestamp ≤ 10⁷
The timestamps across all calls to set are strictly increasing.
At most 2 * 10⁵ calls to set and get in total.
"""
from typing import List, Optional
from collections import defaultdict


class TimeMap:
    def __init__(self):
        self.store = defaultdict(list)

    def set(self, key: str, value: str, timestamp: int) -> None:
        self.store[key].append((timestamp,value))

    def get(self, key: str, timestamp: int) -> str:
        pairs = self.store.get(key)
        if not pairs: return ""

        l, r = 0, len(pairs) - 1
        res = ""

        while l <= r:
            mid = (l+r) // 2
            t, v = pairs[mid]
            if t <= timestamp:
                res = v
                l = mid + 1
            else: r = mid + 1
        return res
