/*
 * @lc app=leetcode.cn id=55 lang=java
 *
 * [55] 跳跃游戏
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
    // 特殊情况：只有一个元素，已经在终点
    if (n == 1) return true;

    int maxReach = nums[0]; // 初始能到达的最远下标

    for (int i = 1; i < n; i++) {
        if (i > maxReach) {
            return false;
        }
        maxReach = Math.max(maxReach, i + nums[i]);
        if (maxReach>=n-1) {
            return true;
        }
    }

    return false;
    }
}
// @lc code=end
