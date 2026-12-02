// LeetCode 287 - Find the Duplicate Number
// Category: Array
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given an array nums of n + 1 integers where every value is in the range [1, n]. Exactly one value is repeated (it may appear two or more times). Return that repeated value.

You must not modify nums and must use only constant extra space.

Examples

Input:  nums = [1, 3, 4, 2, 2]
Output: 2

Input:  nums = [3, 1, 3, 4, 2]
Output: 3

Input:  nums = [3, 3, 3, 3, 3]
Output: 3

Constraints

1 ≤ n ≤ 10⁵
length of nums = n + 1
1 ≤ nums[i] ≤ n
Exactly one value repeats; all others appear once.

Follow-up: can you prove a duplicate must exist? Can you solve it in linear time?
*/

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
