/*
 * @lc app=leetcode.cn id=75 lang=java
 *
 * [75] 颜色分类
 */

// @lc code=start
class Solution {
    public void sortColors(int[] nums) {
        int p2 = nums.length - 1, i = 0, p0 = 0;
        while (i<=p2) {
            if (nums[i] == 0 && p0 < i) {
                int temp = nums[p0];
                nums[p0] = nums[i];
                nums[i] = temp;
                p0 += 1;
                continue;
            }
            if (nums[i] == 2 && p2 > i) {
                int temp = nums[p2];
                nums[p2] = nums[i];
                nums[i] = temp;
                p2 -= 1;
                continue;
            }
            i += 1;
        }

    }
}
// @lc code=end

