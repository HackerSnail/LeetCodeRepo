#
# @lc app=leetcode.cn id=8 lang=python3
#
# [8] 字符串转换整数 (atoi)
#

# @lc code=start
#溢出判断 必须是和 MAX_INT // 10 比较，不能和 MAX_INT 直接比！
class Solution:
    def myAtoi(self, s: str) -> int:
        MAX_INT:int = 2147483647
        MIN_INT:int = -2147483648
        hasSign:bool = False
        read: bool = False
        factory, res = 1, 0
        
        for i, c in enumerate(s):
            if c == ' ':
                if read or hasSign:
                    break
            elif c in '+-':
                if read or hasSign:
                    break
                hasSign = True
                # 读到符号
                factory = -1 if c == '-' else 1
            elif c.isdigit():
                read = True
                digit = int(c)
                suffix = factory * digit
                # 溢出判断
                if res > MAX_INT // 10 or (res == MAX_INT // 10 and suffix > 7):
                    return MAX_INT
                if res <  -(MAX_INT // 10) or (res == -(MAX_INT // 10) and  suffix < -8):
                    return MIN_INT
                    
                res = res * 10 + suffix
            else:
                break
        return res

# @lc code=end

