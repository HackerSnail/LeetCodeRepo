/*
 * @lc app=leetcode.cn id=4 lang=cpp
 *
 * [4] 寻找两个正序数组的中位数
 */
#include <vector>
#include <span>
#include <algorithm>
#include <iostream>
using namespace std;
// @lc code=start
class Solution {
public:
    // double findMedianSortedArrays(vector<int>& nums1, vector<int>& nums2) {
    //     int m = nums1.size();
    //     int n = nums2.size();
    //     int k1 = (m+n+1)/2;
    //     int k2 = (m+n+2)/2;
    //     int num1 = findKth(nums1,0,nums2,0,k1);
    //     int num2 = findKth(nums1,0,nums2,0,k2);
    //     return (num1+num2)/2.0;
        
    // }
    // int findKth(vector<int>& nums1, int pos1, vector<int>& nums2, int pos2, int k) {
    //     int m = nums1.size() - pos1;
    //     int n = nums2.size() - pos2;
    //     if(m>n) return findKth(nums2,pos2,nums1,pos1,k);
    //     if (m==0)
    //     {
    //         return nums2[pos2+k-1];
    //     }
    //     if (k==1)
    //     {
    //         return min(nums1[pos1],nums2[pos2]);
    //     }
    //     int i=min(k/2,m);
    //     int j=k-i;
    //     if (nums1[pos1+i-1]<nums2[pos2+j-1]) 
    //     {
    //         return findKth(nums1,pos1+i,nums2,pos2,k-i);
    //     }
    //     else
    //     {
    //         return findKth(nums1,pos1,nums2,pos2+j,k-j);
    //     }
        
    // }
    // double findMedianSortedArrays(vector<int> &nums1, vector<int> &nums2)
    // {
    //     // 确保 nums1 是较短的数组
    //     if (nums1.size() > nums2.size())
    //     {
    //         return findMedianSortedArrays(nums2, nums1);
    //     }

    //     int m = nums1.size();
    //     int n = nums2.size();
    //     int left = 0, right = m; // 对 nums1 进行二分

    //     // halfLen 是左半边应该有的元素总数
    //     // (m + n + 1) 是为了处理奇数情况，让左半边多一个元素
    //     int halfLen = (m + n + 1) / 2;

    //     while (left <= right)
    //     {
    //         // i 是 nums1 的分割线（左边有 i 个元素）
    //         // j 是 nums2 的分割线（左边有 j 个元素）
    //         int i = (left + right) / 2;
    //         int j = halfLen - i;

    //         // 处理边界情况：如果 i > 0 且 nums1 的左边最大值 > nums2 的右边最小值
    //         // 说明 i 切得太靠右了，需要向左移
    //         if (i > 0 && nums1[i - 1] > nums2[j])
    //         {
    //             right = i - 1;
    //         }
    //         // 处理边界情况：如果 i < m 且 nums2 的左边最大值 > nums1 的右边最小值
    //         // 说明 i 切得太靠左了，需要向右移
    //         else if (i < m && j > 0 && nums2[j - 1] > nums1[i])
    //         {
    //             left = i + 1;
    //         }
    //         // 找到了完美的分割点！
    //         else
    //         {
    //             int maxLeft = 0;
    //             // 计算“左半边”的最大值
    //             if (i == 0)
    //             {
    //                 maxLeft = nums2[j - 1];
    //             }
    //             else if (j == 0)
    //             {
    //                 maxLeft = nums1[i - 1];
    //             }
    //             else
    //             {
    //                 maxLeft = max(nums1[i - 1], nums2[j - 1]);
    //             }

    //             // 如果总长度是奇数，中位数就是左半边的最大值
    //             if ((m + n) % 2 == 1)
    //                 return maxLeft;

    //             int minRight = 0;
    //             // 计算“右半边”的最小值
    //             if (i == m)
    //             {
    //                 minRight = nums2[j];
    //             }
    //             else if (j == n)
    //             {
    //                 minRight = nums1[i];
    //             }
    //             else
    //             {
    //                 minRight = min(nums1[i], nums2[j]);
    //             }

        //             // 如果总长度是偶数，中位数是 (左最大 + 右最小) / 2
        //             return (maxLeft + minRight) / 2.0;
        //         }
        //     }
        //     return 0.0;
        // }
        // 寻找两个有序 span 的第 k 小元素（k 从 1 开始计数）
        int findKth(span<int> nums1, span<int> nums2, int k)
        {
            // 确保 nums1 是较短的区间，减少递归次数
            if (nums1.size() > nums2.size())
            {
                return findKth(nums2, nums1, k);
            }

            // 情况1：nums1 为空，直接返回 nums2 的第 k 小元素
            if (nums1.empty())
            {
                return nums2[k - 1];
            }

            // 情况2：找第 1 小元素，返回两个区间首元素的最小值
            if (k == 1)
            {
                return min(nums1[0], nums2[0]);
            }

            // 计算要比较的步长（取 k/2 和区间长度的较小值，防止越界）
            int i = min(static_cast<size_t>(k / 2), nums1.size());
            int j = k - i;

            // 比较两个区间的第 i/j 个元素，排除不可能包含第 k 小的部分
            if (nums1[i - 1] < nums2[j - 1])
            {
                // 排除 nums1 的前 i 个元素，传递 nums1[i...] 的切片
                return findKth(nums1.subspan(i), nums2, k - i);
            }
            else
            {
                // 排除 nums2 的前 j 个元素，传递 nums2[j...] 的切片
                return findKth(nums1, nums2.subspan(j), k - j);
            }
        }

        double findMedianSortedArrays(vector<int> & nums1, vector<int> & nums2)
        {
            size_t m = nums1.size();
            size_t n = nums2.size();
            // 奇数长度取中间一个，偶数长度取中间两个的平均值
            int k1 = (m + n + 1) / 2;
            int k2 = (m + n + 2) / 2;

            // 将 vector 转为 span，直接传递区间
            int num1 = findKth(span(nums1), span(nums2), k1);
            int num2 = findKth(span(nums1), span(nums2), k2);

            return (num1 + num2) / 2.0;
        }
};
// @lc code=end

