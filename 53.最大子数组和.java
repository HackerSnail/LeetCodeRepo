/*
 * @lc app=leetcode.cn id=53 lang=java
 *
 * [53] 最大子数组和
 */

// @lc code=start
class Solution {
    public int maxSubArray(int[] nums) {
        int res = nums[0];
        int pre = 0;
        for (int i : nums) {
            // 这里的逻辑完全等价于 Math.max，但避免了函数调用开销
            // 如果 pre > 0，说明前面的和是正贡献，加上它；否则抛弃前面的，从 i 重新开始
            pre = (pre > 0) ? pre + i : i;

            // 更新全局最大值
            res = (pre > res) ? pre : res;
        }
        return res;
        
    }
}
// @lc code=end

