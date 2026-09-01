/*
 * @lc app=leetcode.cn id=45 lang=java
 *
 * [45] 跳跃游戏 II
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    // public int jump(int[] nums) {
    //     int currentPos = 0, end = 0, step = 0;
    //     for (int i = 0; i < nums.length-1; i++) {
    //         currentPos = Math.max(currentPos, i+ nums[i]);
    //         if (i==end) {
    //             end = currentPos;
    //             step++;
    //         }
    //     }
    //     return step;
    // }
    public int jump(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] + j >=i) {
                    dp[i] = Math.min(dp[j] + 1, dp[i]);
                }
            }
        }
        return dp[n - 1];
    }
}
// @lc code=end

