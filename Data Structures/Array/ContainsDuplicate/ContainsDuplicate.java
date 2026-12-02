// LeetCode 217 - Contains Duplicate
// Category: Array
// On LeetCode, paste from the "class" line down (leave out package/import lines).
package Array.ContainsDuplicate;

import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<Integer>();
        for(int num:nums){
            if(seen.contains(num))
                return true;
            seen.add(num);
        }
        return false;
    }
}
