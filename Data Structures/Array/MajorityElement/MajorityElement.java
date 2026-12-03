// LeetCode 169 - Majority Element
// Category: Array
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Given an array nums of size n, return the majority element: the value that appears more than n / 2 times (rounded down). You can assume the majority element always exists.

Examples

Input:  nums = [3, 2, 3]
Output: 3

Input:  nums = [2, 2, 1, 1, 1, 2, 2]
Output: 2

Constraints

1 ≤ n ≤ 5 * 10⁴
-10⁹ ≤ nums[i] ≤ 10⁹

Follow-up: can you solve it in O(n) time and O(1) extra space?
*/

package Array.MajorityElement;

import java.util.*;

class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int num:nums){
            if(!freq.containsKey(num))
             freq.put(num,1);
            else{
                freq.put(num,freq.get(num) + 1);
            }
        }

        int maxCount = Collections.max(freq.values());
        int key = 0;

        for(Map.Entry<Integer,Integer> entry: freq.entrySet()){
            if(entry.getValue() == maxCount){
                key = entry.getKey();
                return entry.getKey();
            }
        }
        return key; 
    }
}
