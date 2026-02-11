/*
 * @lc app=leetcode.cn id=6 lang=cpp
 *
 * [6] Z 字形变换
 */
#include <string>
#include <vector>
using namespace std;
// @lc code=start
class Solution {
public:
    string convert(string s, int numRows) {
        int len = s.size();
        if (numRows == 1 || numRows >= len) {
            return s;
        }
        std::vector<std::string> rows(numRows);
        int curRow = 0;
        bool goingDown = false;
        for (char c : s) {
            rows[curRow].push_back(c);
            if (curRow == 0 || curRow == numRows - 1) {
                goingDown = !goingDown;
            }
            curRow += goingDown ? 1 : -1;
        }
        string result;
        for (string row : rows) {
          result.append(row);
        }
        return result;
    }
};
// @lc code=end

