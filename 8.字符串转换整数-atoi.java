/*
 * @lc app=leetcode.cn id=8 lang=java
 *
 * [8] 字符串转换整数 (atoi)
 */

// @lc code=start
class Solution {
    public int myAtoi(String s) {
        int read=-1; //还没开始读
        int res=0; //存结果
        int factory = 1; // 结果正负
        boolean hasSign = false; // 标记是否已经读过符号
        for (int i=0,len=s.length();i<len;i++){
            char c=s.charAt(i);
            if (c>='0'&&c<='9') {
                read=1; // 遇到数字才开始读
                if (res == 0 && i!=0&&s.charAt(i-1)=='-') {
                    factory =-1; 
                } 
                if (res == 0 && i != 0 && s.charAt(i - 1) == '+') {
                    factory = 1;
                }

                int suffix = factory * (c - '0');
                //越界判断
                if (res > Integer.MAX_VALUE / 10 || (res == Integer.MAX_VALUE / 10 && suffix > 7)) {
                    res = Integer.MAX_VALUE;
                    break;
                }
                if (res < Integer.MIN_VALUE / 10 || (res == Integer.MIN_VALUE / 10 && suffix < -8)) {
                    res = Integer.MIN_VALUE;
                    break;
                }
                //没有越界就把数添加到之前数的尾部
               res = res * 10 + suffix;

            } else if (read == 1) {
                break;
            }else if (c == ' ') {
                if (hasSign)
                    break;
            }else if (c == '+' || c == '-') {
                if (hasSign || read == 1) {
                    break;
                }
                factory = c == '-' ? -1 : 1;
                hasSign = true;
            } else  {
                    break;
                }
             
            }             
        
        return res;
    }

}
/*你现在的核心错误（超级关键）
你只在 数字前面一位是 - / + 才改符号但真实情况是：符号可能跟数字隔了空格，符号可能在最开头你这种写法 90% 用例都会错
*/
// @lc code=end

