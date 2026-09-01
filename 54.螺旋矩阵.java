/*
 * @lc app=leetcode.cn id=54 lang=java
 *
 * [54] 螺旋矩阵
 */

// @lc code=start

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            return new ArrayList<>();
        }
        int m = matrix.length, n = matrix[0].length;
        boolean[][] vis = new boolean[m][n];
        int[][] direction = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
        List<Integer> ans = new ArrayList<>();
        int totalsize = m * n;
        int dirIndex = 0;
        int row = 0, col = 0;

        for (int i = 0; i < totalsize; i++) {
            ans.add(matrix[row][col]);
            vis[row][col] = true;
            int nextRow = row + direction[dirIndex][0];
            int nextCol = col + direction[dirIndex][1];
            if (nextRow < 0 || nextRow >= m || nextCol < 0 || nextCol >= n || vis[nextRow][nextCol]) {
                dirIndex = (dirIndex + 1) % 4;
                nextRow = row + direction[dirIndex][0];
                nextCol = col + direction[dirIndex][1];
            }
            row = nextRow;
            col = nextCol;
        }
        return ans;

    }
}
// @lc code=end
