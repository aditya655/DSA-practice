"""
LeetCode 146 - LRU Cache
Category: Design

Design a data structure that works as a Least Recently Used (LRU) cache: a fixed-size cache that, when full, evicts the key that was used least recently.

Implement the LRUCache class:
- LRUCache(int capacity): initializes the cache with a positive capacity.
- int get(int key): returns the value for key if it exists, otherwise -1.
- void put(int key, int value): updates the value if key exists, otherwise adds the pair. If this pushes the number of keys over capacity, evict the least recently used key.

Both get and put count as "using" a key.
get and put must each run in O(1) average time.

Example

Input:  ["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
        [[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
Output: [null, null, null, 1, null, -1, null, -1, 3, 4]

Explanation:
put(1, 1)          # cache: {1=1}
put(2, 2)          # cache: {1=1, 2=2}
get(1)    -> 1
put(3, 3)          # key 2 was used least recently, so it's evicted cache: {1=1, 3=3}
get(2)    -> -1
put(4, 4)          # key 1 is evicted cache: {3=3, 4=4}
get(1)    -> -1
get(3)    -> 3
get(4)    -> 4

Constraints

1 ≤ capacity ≤ 3000
0 ≤ key ≤ 10⁴
0 ≤ value ≤ 10⁵
At most 2 * 10⁵ calls to get and put.
"""
from typing import List, Optional

class Node:

    def __init__(self, key:int, val:int):
        self.key = key
        self.val = val
        self.prev = None
        self.next = None

class LRUCache:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.cache = {}
        self.head = Node(0,0)
        self.tail = Node(0,0)
        self.head.next = self.tail
        self.tail.prev = self.head


    def get(self, key: int) -> int:
        if key not in self.cache: return -1
        node = self.cache[key]
        self.markRecent(node)
        return node.val

    def put(self, key: int, value: int) -> None:
        if key in self.cache:
            node = self.cache[key]
            node.val = value
            self.markRecent(node)
            return
            
        if len(self.cache) == self.capacity:
            lru = self.head.next
            self.remove(lru)
            del self.cache[lru.key]
                
        node = Node(key,value)
        self.cache[key] = node
        self.addToEnd(node)

    def markRecent(self, n:Node) -> None:
            self.remove(n)
            self.addToEnd(n)
    
    def remove(self, n:Node) -> None:
        prev = n.prev
        newPoint = n.next
        prev.next = newPoint
        newPoint.prev = prev
    
    def addToEnd(self,n:Node) -> None:
        last = self.tail.prev
        last.next = n
        n.next = self.tail
        self.tail.prev = n
        self.tail.next = None
        n.prev = last
