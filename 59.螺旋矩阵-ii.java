/*
 * @lc app=leetcode.cn id=59 lang=java
 *
 * [59] 螺旋矩阵 II
 */



// @lc code=start
class Solution {
    public int[][] generateMatrix(int n) {
        int totalsize = n * n;
        int[][] direction = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
        int[][] matrix=new int[n][n];
        // boolean[][] vis = new boolean[n][n];
        int directIndex = 0;
        int row = 0, col = 0;
        for (int i = 1; i <= totalsize; i++) {
            int nextRow = row + direction[directIndex][0];
            int nextCol = col + direction[directIndex][1];
            if (nextRow < 0 || nextRow >= n || nextCol < 0 || nextCol >= n || matrix[nextRow][nextCol] != 0) {//vis[nextRow][nextCol]) {
                directIndex = (directIndex + 1) % 4;
                nextRow = row + direction[directIndex][0];
                nextCol = col + direction[directIndex][1];
            }
            matrix[row][col] = i;
            // vis[row][col] = true;
            row = nextRow;
            col = nextCol;

        }
        return matrix;
    }
}
// @lc code=end
