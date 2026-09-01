/*
 * @lc app=leetcode.cn id=71 lang=java
 *
 * [71] 简化路径
 */

// @lc code=start

import java.util.Stack;

class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        String[] dirs = path.split("/");
        for (String string : dirs) {
            if (string.equals(".")||string.equals("")) {
                continue;
            } else if (string.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                stack.add(string);
            }
        }
        return "/"+String.join("/", stack);
    }
}
// @lc code=end

