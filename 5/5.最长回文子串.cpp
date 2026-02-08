/*
 * @lc app=leetcode.cn id=5 lang=cpp
 *
 * [5] 最长回文子串
 */

// @lc code=start
#include <string>
using namespace std;
class Solution {
public:
  string longestPalindrome(string s) {
    int n = s.size();
    if (n < 2) {
      return s;
    }
    int maxLen = 1;
    int begin = 0;
    for (int i = 0; i < n - 1; i++) {
      int len1 = expandAroundCenter(s, i, i);
      int len2 = expandAroundCenter(s, i, i + 1);
      int len = max(len1, len2);
      if (len > maxLen) {
        maxLen = len;
        begin = i - (len - 1) / 2;
      }
    }
    return s.substr(begin, maxLen);
  }
private:
  int expandAroundCenter(const string& s, int left, int right) {
    int n = s.size();
    int i = left;
    int j = right;
    while (i >= 0 && j < n && s[i] == s[j]) {
      i--;
      j++;
    }
    return j - i - 1;
  }
};
// @lc code=end

