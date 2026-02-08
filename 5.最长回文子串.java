/*
 * @lc app=leetcode.cn id=5 lang=java
 *
 * [5] 最长回文子串
 */

// @lc code=start
class Solution {
    /**
     * 寻找字符串中的最长回文子串
     * 
     * @param s 输入的字符串
     * @return 最长的回文子串
     * 
     * 算法思路：
     * 使用中心扩展法，遍历字符串中的每个字符作为回文中心，向两边扩展寻找最长回文
     * 
     * 时间复杂度：O(n²)，其中n是字符串长度
     * 空间复杂度：O(1)，只使用了常数级别的额外空间
     */
    public String longestPalindrome(String s) {
        // 边界条件：空字符串或长度为1的字符串本身就是回文
        if (s == null || s.length() < 2) {
            return s;
        }
        
        // 记录最长回文子串的起始位置和长度
        int start = 0;       // 最长回文的起始索引
        int maxLen = 1;      // 最长回文的长度（初始化为1，因为单个字符也是回文）
        
        // 遍历字符串中的每个字符，作为回文的中心
        for (int i = 0; i < s.length(); i++) {
            // 计算以i为中心的奇数长度回文（如"aba"）
            int len1 = expandAroundCenter(s, i, i);
            // 计算以i和i+1为中心的偶数长度回文（如"abba"）
            int len2 = expandAroundCenter(s, i, i + 1);
            // 取两种情况中的最大值
            int len = Math.max(len1, len2);
            
            // 如果当前回文长度大于之前记录的最长回文长度，更新记录
            if (len > maxLen) {
                maxLen = len;
                // 计算最长回文的起始位置
                // 公式推导：中心位置为i，长度为len，起始位置 = i - (len - 1) / 2
                // (len - 1)/2 确保了奇数和偶数长度都能正确计算起始位置
                start = i - (len - 1) / 2;
            }
        }
        
        // 截取并返回最长回文子串
        return s.substring(start, start + maxLen);
    }
     /**
     * 中心扩展法：从指定中心向两边扩展寻找最长回文子串
     * 
     * @param s     输入的字符串
     * @param left  左中心索引（对于奇数长度回文，left=right；对于偶数长度回文，left=right-1）
     * @param right 右中心索引
     * @return      以当前中心扩展得到的最长回文子串长度
     * 
     * 算法原理：
     * 1. 初始时，左指针i=left，右指针j=right
     * 2. 当i >= 0（左边界检查）、j < n（右边界检查）且s[i] == s[j]（字符相等）时：
     *    - 左指针i向左移动一位（i--）
     *    - 右指针j向右移动一位（j++）
     * 3. 当停止扩展时，实际回文串的范围是[i+1, j-1]（因为最后一次循环后i和j已超出有效范围）
     * 4. 回文串长度 = (j-1) - (i+1) + 1 = j - i - 1
     */
    private int expandAroundCenter(String s, int left, int right) {
        int n = s.length();
        int i = left, j = right;
        // 从中心向两边扩展，直到字符不相等或超出字符串边界
        while (i >= 0 && j < n && s.charAt(i) == s.charAt(j)) {
            i--;  // 向左扩展
            j++;  // 向右扩展
        }
        // 返回回文子串的长度
        return j - i - 1;
    }
    /**
     * 方法功能说明：寻找字符串中的最长回文子串
    
    * 变量初始化说明
    * 循环遍历的作用（每个字符作为回文中心）
    * 两种回文类型的处理（奇数长度和偶数长度）
    * 最长回文更新逻辑
    * 起始位置计算公式的推导
   */
}
// @lc code=end

