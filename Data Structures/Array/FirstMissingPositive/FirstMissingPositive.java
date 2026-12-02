// LeetCode 41 - First Missing Positive
// Category: Array
// On LeetCode, paste from the "class" line down (leave out package/import lines).
package Array.FirstMissingPositive;

import java.util.*;

class Solution {
    public int firstMissingPositive(int[] nums) {
        int firstPosNum = Integer.MAX_VALUE;
        int lastPosNum = Integer.MIN_VALUE;
        boolean hasPositive = false;
        for(int num:nums){
            if(num < 1)
                continue;
            hasPositive = true;
            if(num < firstPosNum)  firstPosNum = num;
            if(num > lastPosNum) lastPosNum = num;
        }

        if(!hasPositive || firstPosNum > 1)
            return 1;
        
    }
}
