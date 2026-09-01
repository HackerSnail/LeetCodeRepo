#
# @lc app=leetcode.cn id=30 lang=python3
#
# [30] 串联所有单词的子串
#

# @lc code=start
class Solution:
    def findSubstring(self, s: str, words: List[str]) -> List[int]:
        from collections import Counter
        if not s or not words:
            return []
        
        word_len = len(words[0])
        word_cnt = len(words)
        total_len = word_len * word_cnt
        s_len = len(s)
        target = Counter(words)
        res = []

        for i in range(word_len):
            left = i
            cur = Counter()
            count = 0

            for right in range(i, s_len - word_len + 1, word_len):
                word = s[right:right + word_len]

                if word not in target:
                    cur.clear()
                    count = 0
                    left = right + word_len
                    continue

                cur[word] += 1
                count += 1

                while cur[word] > target[word]:
                    left_word = s[left:left + word_len]
                    cur[left_word] -= 1
                    count -= 1
                    left += word_len

                if count == word_cnt:
                    res.append(left)
        return res
        
# @lc code=end

