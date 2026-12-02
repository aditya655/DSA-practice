// LeetCode 217 - Contains Duplicate
// Category: Array
#include <iostream>
#include <vector>
#include <string>
#include <unordered_map>
#include <unordered_set>
#include <map>
#include <set>
#include <queue>
#include <stack>
#include <deque>
#include <algorithm>
#include <climits>
#include <cstdint>
using namespace std;

class Solution {
public:
    bool containsDuplicate(vector<int>& nums) {
        unordered_set<int> s;
        for(int num:nums){
            if(s.count(num))
              return true;
            s.insert(num);
        }
        return false;
    }
};
