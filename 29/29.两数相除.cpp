/*
 * @lc app=leetcode.cn id=29 lang=cpp
 *
 * [29] 两数相除
 */
#include <climits>
#include <cstdlib>
// @lc code=start
class Solution {
public:
  int divide(int dividend, int divisor) {
    if (dividend==INT_MIN && divisor==-1) {
        return INT_MAX;
    }
    bool negative = (dividend < 0) ^ (divisor < 0);
    long dividend_abs = std::labs((long)dividend);
    long divisor_abs = std::labs((long)divisor);
    long res = 0;
    for (int i = 31; i >= 0; --i) {
      if (dividend_abs / divisor_abs >= (1LL << i)) {
        res += 1LL << i;
        dividend_abs -= divisor_abs << i;
      }
    }
    return negative?-res:res;
    }
};
// @lc code=end

