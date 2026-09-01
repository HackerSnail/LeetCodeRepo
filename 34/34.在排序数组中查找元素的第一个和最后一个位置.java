/*
 * @lc app=leetcode.cn id=34 lang=java
 *
 * [34] 在排序数组中查找元素的第一个和最后一个位置
 */
// @lc code=start
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int numsLen = nums.length;
        int[] res = new int[2];
        int left, right, mid, start,end;
        left = 0;
        right = numsLen - 1;
        start = -1;
        end = -1;
        if (numsLen == 0 || target < nums[0] || target > nums[numsLen - 1]) {
            return new int[]{-1,-1};
        }
        while (left <= right) {
            mid = (left + right) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else if (nums[mid] == target) {
                start = mid;
                right = mid - 1;
            } else {
                right = mid - 1;
            }
        }
        left = 0;
        right = numsLen - 1;
        while (left <= right) {
            mid = (left + right) / 2;
            if (nums[mid] > target) {
                right = mid - 1;
            } else if (nums[mid] == target) {
                end = mid;
                left = mid + 1;
            } else {
                left = mid + 1;
            }
        }
        res[0] = start;
        res[1] = end;
        return res;
    }
}
// @lc code=end

