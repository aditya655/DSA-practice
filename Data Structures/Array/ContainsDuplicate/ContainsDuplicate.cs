// LeetCode 217 - Contains Duplicate
// Category: Array
using System;
using System.Collections.Generic;
using System.Linq;

public class Solution {
    public bool ContainsDuplicate(int[] nums) {
        var s = new HashSet<int>();
        foreach(int num in nums)
        {
            if(s.Contains(num))
                return true;
            s.Add(num);
        }
        return false; // TODO
    }
}
