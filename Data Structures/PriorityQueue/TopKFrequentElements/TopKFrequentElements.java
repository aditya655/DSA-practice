// LeetCode 347 - Top K Frequent Elements
// Category: PriorityQueue
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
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
*/

package PriorityQueue.TopKFrequentElements;

import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] mostFrequent = new int[k];
        Map<Integer,Integer> count = new HashMap<>();
        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b) -> count.get(a) - count.get(b));

        for(int num: nums)
           count.put(num,count.getOrDefault(num,0) + 1);
        for(int num: count.keySet()){
            minHeap.add(num);
            if(minHeap.size() > k){
                minHeap.poll();
            }
        }

        for(int i = 0; i < k; i++)
            mostFrequent[i] = minHeap.poll();
        return mostFrequent;
    }
}
