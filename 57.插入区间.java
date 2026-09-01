/*
 * @lc app=leetcode.cn id=57 lang=java
 *
 * [57] 插入区间
 */

// @lc code=start

import java.util.Arrays;
import java.util.LinkedList;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        LinkedList<int[]> ans = new LinkedList<>();
        boolean isIserted = false;
        for (int[] interval : intervals) {
            if (interval[1] < newInterval[0]) {
                ans.add(interval);
            } else if (interval[0] > newInterval[1]) {
                if (!isIserted) {
                    ans.add(newInterval);
                    isIserted = true;
                }
                ans.add(interval);
            } else {
                newInterval[0] = Math.min(interval[0], newInterval[0]);
                newInterval[1] = Math.max(interval[1], newInterval[1]);
            }
        }
        if (!isIserted) {
            ans.add(newInterval);
        }
        
        return ans.toArray(new int[ans.size()][]);

    }
    // public int[][] insert(int[][] intervals, int[] newInterval) {
    //     intervals = Arrays.copyOf(intervals, intervals.length + 1);
    //     intervals[intervals.length - 1] = newInterval;
    //     Arrays.sort(intervals,(a,b)->a[0]-b[0]);
    //     LinkedList<int[]> ans = new LinkedList<>();
    //     for (int[] interval : intervals) {
    //         if (ans.isEmpty()||ans.getLast()[1]<interval[0]) {
    //             ans.add(interval);
    //         } else {
    //             ans.getLast()[1] = Math.max(ans.getLast()[1], interval[1]);
    //         }
    //     }
    //     return ans.toArray(new int[ans.size()][]);
    // }
}
// @lc code=end

