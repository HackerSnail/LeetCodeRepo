/*
 * @lc app=leetcode.cn id=73 lang=java
 *
 * [73] 矩阵置零
 */

// @lc code=start
class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        long[] rowMask = new long[(m + 63) / 64];
        long[] colMask = new long[(n + 63) / 64];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    rowMask[i >> 6] |= (1L << (i & 63));
                    colMask[j >> 6] |= (1L << (j & 63));
                }
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (((rowMask[i >> 6] >>> (i & 63)) & 1) == 1 ||
                        ((colMask[j >> 6] >>> (j & 63)) & 1) == 1){
                    matrix[i][j] = 0;
                }
            }
        }
    }
}
// @lc code=end

