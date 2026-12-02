// LeetCode 287 - Find the Duplicate Number
// Category: Array
// On LeetCode, paste from the "class" line down (leave out package/import lines).
package Array.FindTheDuplicateNumber;

import java.util.*;

class Solution {
    public int findDuplicate(int[] nums) {
        // Phase 1: find a meeting point inside the cycle
        int slow = nums[0];
        int fast = nums[0];

        do{ 
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Phase 2: find the entrance to the cycle
        slow = nums[0];
        while (slow != fast){
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;

       
    }
}
