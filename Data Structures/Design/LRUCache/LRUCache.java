// LeetCode 146 - LRU Cache
// Category: Design
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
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
put(3, 3)          # key 2 was used least recently, so it's evicted; cache: {1=1, 3=3}
get(2)    -> -1
put(4, 4)          # key 1 is evicted; cache: {3=3, 4=4}
get(1)    -> -1
get(3)    -> 3
get(4)    -> 4

Constraints

1 ≤ capacity ≤ 3000
0 ≤ key ≤ 10⁴
0 ≤ value ≤ 10⁵
At most 2 * 10⁵ calls to get and put.
*/

package Design.LRUCache;

import java.util.*;

class LRUCache {
    private static class Node{
        int key;
        int val;
        Node prev;
        Node next;

        Node(int key, int val){
            this.key = key;
            this.val = val;
        }

    }

    private int capacity;
    private Map<Integer,Node> cache;
    private Node head = new Node(0,0);
    private Node tail = new Node(0,0);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>(capacity);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if(!cache.containsKey(key)) return -1;
        Node node = cache.get(key);
        markRecent(node);
        return node.val;
        
    }

    public void put(int key, int value) {
        if(cache.containsKey(key)){
            Node node = cache.get(key);
            node.val = value;
            markRecent(node);
            return;
        }
    
        if(cache.size() == capacity){
            Node lru = head.next;
            remove(lru);
            cache.remove(lru.key);

        }
        
        Node node = new Node(key,value);
        cache.put(key,node);
        addToEnd(node);
    }

    private void markRecent(Node n){
        remove(n);
        addToEnd(n);

    }

    private void remove(Node n){
        Node prev = n.prev;
        Node newPoint = n.next;
        prev.next = newPoint;
        newPoint.prev = prev;
      
    }

    private void addToEnd(Node n)  {
        Node last = tail.prev;
        last.next = n;
        n.next = tail;
        tail.prev = n;
        tail.next = null;
        n.prev = last;

    }
}
