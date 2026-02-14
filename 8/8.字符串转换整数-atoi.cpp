/*
 * @lc app=leetcode.cn id=8 lang=cpp
 *
 * [8] 字符串转换整数 (atoi)
 */
#include <string>
// 有些编译器需要 cctype 里的 isdigit
#include <cctype>
// 里面有 INT_MAX, INT_MIN
#include <climits>

using namespace std;
// @lc code=start
class Solution {
public:
    int myAtoi(string s) {
      bool hasSign = false;
      bool read = false;
      int factory = 1;
      long long res = 0;

      for (char c : s) {
        if (c == ' ') {
          if (read || hasSign)
            break;
        } else if (c == '+' || c == '-') {
          if (read || hasSign)
            break;
          hasSign = true;
          factory = (c == '-') ? -1 : 1;
        } else if (isdigit(c)) {
          read = true;
          int digit = c - '0';

          if (res > INT_MAX / 10 || (res == INT_MAX / 10 && digit > 7))
            return INT_MAX;
          if (res < -(INT_MAX / 10) || (res == -(INT_MAX / 10) && digit > 8))
            return INT_MIN;

          res = res * 10 + factory * digit;
        } else {
          break;
        }
      }
      return (int)res;
    }
};
// @lc code=end

