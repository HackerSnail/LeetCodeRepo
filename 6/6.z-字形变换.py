#
# @lc app=leetcode.cn id=6 lang=python3
#
# [6] Z 字形变换
#
from typing import List
# @lc code=start
class Solution:
    def convert(self, s: str, numRows: int) -> str:
        n: int = len(s)
        if numRows == 1 or numRows >= n:
            return s
        rows: List[str] = [''] * numRows
        curRow: int = 0
        goingDown: bool = False
        for c in s:
            rows[curRow] += c
            if curRow == 0 or curRow == numRows - 1:
                goingDown = not goingDown
            curRow += 1 if goingDown else -1
        return ''.join(rows)
# @lc code=end

