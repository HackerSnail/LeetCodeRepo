/*
 * @lc app=leetcode.cn id=56 lang=java
 *
 * [56] 合并区间
 */

// @lc code=start

import java.util.Arrays;
import java.util.LinkedList;


class Solution {
    public int[][] merge(int[][] intervals) {
        // Arrays.sort(intervals, (a, b) -> (a[0] - b[0]));
        // LinkedList<int[]> ans = new LinkedList<>();
        // for (int[] interval : intervals) {
        //     if (ans.isEmpty() || ans.getLast()[1] < interval[0]) {
        //         ans.add(interval);
        //     } else {
        //         ans.getLast()[1] = Math.max(ans.getLast()[1], interval[1]);
        //     }
        // }
        // return ans.toArray(new int[ans.size()][]);
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        int k = 0; // k 表示合并后有效区间的最后一个下标

        for (int i = 1; i < intervals.length; i++) {
            // 当前区间和上一个有效区间重叠
            if (intervals[i][0] <= intervals[k][1]) {
                // 合并：更新右边界为两者最大值
                intervals[k][1] = Math.max(intervals[k][1], intervals[i][1]);
            } else {
                // 不重叠：k 前进一位，把当前区间搬过来
                k++;
                intervals[k] = intervals[i];
            }
        }

        // 只需要返回前 k+1 个区间
        return Arrays.copyOf(intervals, k + 1);
    }
}
// @lc code=end

