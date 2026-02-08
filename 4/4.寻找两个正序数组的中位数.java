/*
 * @lc app=leetcode.cn id=4 lang=java
 *
 * [4] 寻找两个正序数组的中位数
 */

// @lc code=start

import java.util.Arrays;

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int k1 = 0, k2 = 0;
        k1 = (m + n + 1) / 2;
        k2 = (m + n + 2) / 2;
    

    
        int res1 = findKth(nums1, nums2, k1);
        int res2 = findKth(nums1, nums2, k2);
        return (res1+res2) / 2.0;
    }

    public int findKth(int[] nums1, int[] nums2, int k) {
        int m = nums1.length;
        int n = nums2.length;
        if (m > n) {
            return findKth(nums2, nums1, k);// 保证nums1的长度小于等于nums2的长度   
        }
        if (m == 0) {
            return nums2[k - 1];
        }
        if (k == 1) {
            return Math.min(nums1[0], nums2[0]);
        }
        int half = k / 2;
        int i = 0, j = 0;
        i = Math.min(half, m);
        j = k - i;
        if (nums1[i - 1] < nums2[j - 1]) {
            return findKth(Arrays.copyOfRange(nums1, i, m), nums2, k - i);
        } else {
            return findKth(nums1, Arrays.copyOfRange(nums2, j, n), k - j);
        }
    }
    // int num1 = findKth(nums1, 0, nums2, 0, k1);
    // int num2 = findKth(nums1, 0, nums2, 0, k2);
    // return (num1 + num2) / 2.0;
    // }

    // // 下标指针版 findKth：start1/start2 是当前数组的起始位置
    // private int findKth(int[] nums1, int start1, int[] nums2, int start2, int k)
    // {
    // int m = nums1.length - start1; // nums1 当前剩余长度
    // int n = nums2.length - start2; // nums2 当前剩余长度

    // // 保证 nums1 剩余长度 ≤ nums2 剩余长度，简化逻辑
    // if (m > n) {
    // return findKth(nums2, start2, nums1, start1, k);
    // }

    // // 终止条件1：nums1 已无元素，直接返回 nums2 的第 k 小
    // if (m == 0) {
    // return nums2[start2 + k - 1];
    // }

    // // 终止条件2：k=1，返回两数组当前首元素的最小值
    // if (k == 1) {
    // return Math.min(nums1[start1], nums2[start2]);
    // }

    // // 计算 i 和 j，核心公式
    // int half = k / 2;
    // int i = Math.min(half, m); // nums1 取 i 个元素
    // int j = k - i; // nums2 取 j 个元素

    // // 比较当前边界元素
    // if (nums1[start1 + i - 1] < nums2[start2 + j - 1]) {
    // // 舍弃 nums1 前 i 个元素，更新 start1，k 减少 i
    // return findKth(nums1, start1 + i, nums2, start2, k - i);
    // } else {
    // // 舍弃 nums2 前 j 个元素，更新 start2，k 减少 j
    // return findKth(nums1, start1, nums2, start2 + j, k - j);
    // }
    // }
}
// @lc code=end
/* 
1 2
3 4
k=2
half=1
*/