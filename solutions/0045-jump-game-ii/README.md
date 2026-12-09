# LeetCode #45 - Jump Game II

- **Difficulty:** Medium
- **Language:** Text
- **Runtime:** N/A
- **Memory:** N/A
- **Date:** Dec 10, 2026
- **Problem Link:** [LeetCode](https://leetcode.com/problems/jump-game-ii/)
- **Topics:** `Array` `Dynamic Programming` `Greedy`

## Problem Statement

You are given a **0-indexed** array of integers `nums` of length `n`. You are initially positioned at index 0.

Each element `nums[i]` represents the maximum length of a forward jump from index `i`. In other words, if you are at index `i`, you can jump to any index `(i + j)` where:

	- `0 

Return *the minimum number of jumps to reach index *`n - 1`. The test cases are generated such that you can reach index `n - 1`.

 

**Example 1:**

```text
Input: nums = [2,3,1,1,4]
Output: 2
Explanation: The minimum number of jumps to reach the last index is 2. Jump 1 step from index 0 to 1, then 3 steps to the last index.
```

**Example 2:**

```text
Input: nums = [2,3,0,1,4]
Output: 2
```

 

**Constraints:**

	- `1

## Solution

```plaintext
class Solution {
    public int jump(int[] nums) {
        int s=0;
        if(nums.length==1){
            return 0;
        }
        if(nums.length==2){
            return 1;
        }
        for(int i=0;i<nums.length;i++){
            int j=i;
            while(j<nums.length){
                j+=nums[i];
                s++;
                if(j==nums.length-1){
                    return s;
                }
            }
        }
        return s;
    }
}
```
