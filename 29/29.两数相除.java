/*
 * @lc app=leetcode.cn id=29 lang=java
 *
 * [29] 两数相除
 */

// @lc code=start
class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend==Integer.MIN_VALUE && divisor==-1) {
            return Integer.MAX_VALUE;
        }
        // 被除数负 异或 除数负
        boolean negative = (dividend < 0) ^ (divisor < 0);
        long dividend_abs = Math.abs((long) dividend);
        long divisor_abs = Math.abs((long) divisor);
        int res=0;
        for (int i = 31; i >=0; i--){      
            if ((divisor_abs<<i)<=dividend_abs) {
                res+=1<<i;
                dividend_abs-=divisor_abs<<i;
            }  
        }
        return negative?-res:res;
    }
}
// @lc code=end

