// LeetCode 13 - Roman to Integer
// Category: String
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Roman numerals use seven symbols:

I = 1, V = 5, X = 10, L = 50, C = 100, D = 500, M = 1000

Symbols are normally written largest to smallest, left to right, and added up (XII = 12). Six cases use subtraction instead, where a smaller symbol comes before a larger one:
IV = 4, IX = 9, XL = 40, XC = 90, CD = 400, CM = 900

Given a valid Roman numeral string s, convert it to an integer.

Examples

Input:  s = "III"
Output: 3

Input:  s = "LVIII"
Output: 58            # L = 50, V = 5, III = 3

Input:  s = "MCMXCIV"
Output: 1994          # M = 1000, CM = 900, XC = 90, IV = 4

Constraints

1 ≤ length of s ≤ 15
s contains only the characters I, V, X, L, C, D, M.
s is a valid Roman numeral in the range [1, 3999].
*/

package String.RomanToInteger;

import java.util.*;

class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> nuMap = new HashMap<Character,Integer>();
        nuMap.put('I',1);
        nuMap.put('V',5);
        nuMap.put('X',10);
        nuMap.put('L',50);
        nuMap.put('C',100);
        nuMap.put('D',500);
        nuMap.put('M',1000);
        int value = 0;

        for(int i = 0; i < s.length(); i++){
            if( i + 1 < s.length() && (nuMap.get(s.charAt(i)) < nuMap.get(s.charAt(i+1))) ){
                value += (nuMap.get(s.charAt(i+1)) - nuMap.get(s.charAt(i)));
                i += 1;
            }
                
            else{
                value += nuMap.get(s.charAt(i));
            }

        }
        return value; 
    }
}
