/*
 * @lc app=leetcode.cn id=3 lang=java
 *
 * [3] 无重复字符的最长子串
 */

// @lc code=start

import java.util.HashMap;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0, max =0;
        HashMap<Character,Integer> hashMap = new HashMap<Character,Integer>();
        if(s.length()<2) {
            return s.length();
        }
        for (int i=0;i<s.length();i++){
            if (hashMap.containsKey(s.charAt(i))) {
                left=Math.max(hashMap.get(s.charAt(i))+1, left);
            }
            hashMap.put(s.charAt(i), i);
            max=Math.max(max, i-left+1);
        }
        return max;
    }
}
// @lc code=end

