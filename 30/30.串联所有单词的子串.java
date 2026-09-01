
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

/*
 * @lc app=leetcode.cn id=30 lang=java
 *
 * [30] 串联所有单词的子串
 */
// @lc code=start

class Solution {

    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> res = new ArrayList<>();
        if (s == null || s.length() == 0 || words == null || words.length == 0) {
            return res;
        }

        int wordLen = words[0].length();
        int wordCount = words.length;
        int sLen = s.length();

        // 统计 words 中每个单词的出现次数
        Map<String, Integer> baseMap = new HashMap<>();
        for (String word : words) {
            baseMap.put(word, baseMap.getOrDefault(word, 0) + 1);
        }

        // 按单词长度分组，共 wordLen 组
        for (int i = 0; i < wordLen; i++) {
            int left = i;
            int right = i;
            int count = 0; // 窗口内匹配的单词数量
            Map<String, Integer> windowMap = new HashMap<>();

            // 滑动窗口遍历当前组
            while (right + wordLen <= sLen) {
                String word = s.substring(right, right + wordLen);
                right += wordLen;

                // 单词不在目标列表中，直接重置窗口
                if (!baseMap.containsKey(word)) {
                    windowMap.clear();
                    count = 0;
                    left = right;
                    continue;
                }

                // 更新窗口内单词计数
                windowMap.put(word, windowMap.getOrDefault(word, 0) + 1);
                count++;

                // 如果当前单词计数超过目标，需要收缩左边界
                while (windowMap.get(word) > baseMap.get(word)) {
                    String leftWord = s.substring(left, left + wordLen);
                    windowMap.put(leftWord, windowMap.get(leftWord) - 1);
                    count--;
                    left += wordLen;
                }

                // 窗口内单词数量等于目标数量，说明找到匹配
                if (count == wordCount) {
                    res.add(left);
                }
            }
        }

        return res;
    }
}
// @lc code=end

