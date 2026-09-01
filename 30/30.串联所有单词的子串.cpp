/*
 * @lc app=leetcode.cn id=30 lang=cpp
 *
 * [30] 串联所有单词的子串
 */
#include <vector>
#include <string>
#include <unordered_map>
using namespace std;
// @lc code=start
class Solution {
public:
    vector<int> findSubstring(string s, vector<string>& words) {
      vector<int> res;
      if (s.empty() || words.empty()) {
        return res;
      }

      int wordLen = words[0].length();
      int wordCount = words.size();
      int sLen = s.length();
      int totalLen = wordLen * wordCount;
      unordered_map<string, int> base;
      for (auto &w : words)
        base[w]++;
      // 核心：按单词长度分组滑动（0 ~ wordLen-1）
      for (int i = 0; i < wordLen; ++i) {
        int left = i;
        int cnt = 0; // 窗口内匹配成功的单词数量
        unordered_map<string, int> window;

        for (int right = i; right + wordLen <= sLen; right += wordLen) {
          // 取出右边单词
          string w = s.substr(right, wordLen);
          // 情况1：单词不存在 → 清空窗口，直接重置
          if (base.find(w) == base.end()) {
            window.clear();
            cnt = 0;
            left = right + wordLen;
            continue;
          }

          // 情况2：单词存在，加入窗口
          window[w]++;
          cnt++;

          // 情况3：超次数了 → 收缩左边界
          while (window[w] > base[w]) {
            string leftW = s.substr(left, wordLen);
            window[leftW]--;
            cnt--;
            left += wordLen;
          }

          // 情况4：刚好匹配成功
          if (cnt == wordCount) {
            res.push_back(left);
          }
        }
      }
      return res;
    }
};
// @lc code=end