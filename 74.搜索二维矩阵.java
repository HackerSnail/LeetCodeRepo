/*
 * @lc app=leetcode.cn id=74 lang=java
 *
 * [74] 搜索二维矩阵
 */

// @lc code=start
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int rowStart = 0, rowEnd = m - 1;
       int  targetRow = -1;

        while (rowStart <= rowEnd) {
            int rowMid = rowStart + ((rowEnd - rowStart) >> 1);

            // 如果 target 在这一行的范围内，锁定这行
            if (target >= matrix[rowMid][0] && target <= matrix[rowMid][n - 1]) {
                targetRow = rowMid;
                break;
            }
            // target 太小，去上面的行找
            else if (target < matrix[rowMid][0]) {
                rowEnd = rowMid - 1;
            }
            // target 太大，去下面的行找
            else {
                rowStart = rowMid + 1;
            }
        }

        // 没找到合适的行
        if (targetRow == -1) return false;
        int colStart = 0, colEnd = n - 1;
        while (colStart <= colEnd) {
            int colMid = colStart + ((colEnd - colStart) >> 1);

            if (matrix[targetRow][colMid] == target) {
                return true;
            } else if (matrix[targetRow][colMid] < target) {
                colStart = colMid + 1;
            } else {
                colEnd = colMid - 1;
            }
        }
        return false;
    }
}
// @lc code=end
