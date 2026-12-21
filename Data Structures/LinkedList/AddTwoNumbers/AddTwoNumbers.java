// LeetCode 2 - Add Two Numbers
// Category: LinkedList
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
You're given two non-empty linked lists that represent two non-negative integers. The digits are stored in reverse order (the head is the ones digit), one digit per node. Add the two numbers and return the sum as a linked list in the same reverse-digit format.

Neither number has leading zeros, except the number 0 itself.

Examples

Input:  l1 = [2, 4, 3], l2 = [5, 6, 4]
Output: [7, 0, 8]     # 342 + 465 = 807

Input:  l1 = [0], l2 = [0]
Output: [0]

Input:  l1 = [9, 9, 9, 9, 9, 9, 9], l2 = [9, 9, 9, 9]
Output: [8, 9, 9, 9, 0, 0, 0, 1]

Constraints

1 ≤ number of nodes in each list ≤ 100
0 ≤ Node.val ≤ 9
The lists represent numbers without leading zeros.
*/

package LinkedList.AddTwoNumbers;

import java.util.*;
import Common.ListNode;

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode result = new ListNode(0);
        ListNode curr = result;
        int carry = 0;

        while(l1 != null || l2 != null || carry != 0 ){
            int val1 = l1 != null ? l1.val:0;
            int val2 = l2 != null ? l2.val:0;
            int sum = val1+val2+carry;
            int digit = 0;
            if(sum >= 10){
                digit = sum - 10;
                carry = 1;
            }
            else{
                carry = 0;
                digit = sum;
            }

            curr.next = new ListNode(digit);
            l1 = l1 != null ? l1.next :null;
            l2 = l2 != null ? l2.next :null;
            curr = curr.next;

        }
        return result.next; 
    }
}
