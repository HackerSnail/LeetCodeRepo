
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * @lc app=leetcode.cn id=47 lang=java
 *
 * [47] 全排列 II
 */
// @lc code=start
class Solution {

    boolean[] vis;

    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> perm = new ArrayList<>();
        vis = new boolean[nums.length];
        Arrays.sort(nums);
        backtrack(nums, ans, 0, perm);
        return ans;
    }

    public void backtrack(int[] nums, List<List<Integer>> ans, int idx, List<Integer> perm) {
        if (idx == nums.length) {
            ans.add(new ArrayList<>(perm));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (vis[i] || i > 0 && nums[i] == nums[i - 1] && !vis[i-1]) {
                continue;
            }
            vis[i] = true;
            perm.add(nums[i]);
            backtrack(nums, ans, idx + 1, perm);
            vis[i] = false;
            perm.remove(idx);


    
        
        }
    }
}
// @lc code=end

