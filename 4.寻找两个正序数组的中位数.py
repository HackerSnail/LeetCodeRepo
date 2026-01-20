#
# @lc app=leetcode.cn id=4 lang=python3
#
# [4] 寻找两个正序数组的中位数
#
from typing import List

# @lc code=start


class Solution:
    def findMedianSortedArrays(self, nums1: List[int], nums2: List[int]) -> float:
        m:int = len(nums1)
        n:int = len(nums2)
        k1: int = (m + n + 1) // 2
        k2: int = (m + n + 2) // 2
        return (self.findKth(nums1, nums2, k1) + self.findKth(nums1, nums2, k2)) / 2
    def findKth(self, nums1: List[int], nums2: List[int], k: int) -> int:
        m:int = len(nums1)
        n:int = len(nums2)
        if m > n:
            return self.findKth(nums2, nums1, k)
        if not nums1:
            return nums2[k-1]
        if k == 1:
            return min(nums1[0], nums2[0])
        half: int = k // 2
        i:int = min(half, m)
        j:int = k - i
        if nums1[i-1] > nums2[j-1]:
            return self.findKth(nums1, nums2[j:], k-j)
        else:
            return self.findKth(nums1[i:], nums2, k-i)
# @lc code=end

