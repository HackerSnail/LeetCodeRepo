/*
 * @lc app=leetcode.cn id=30 lang=rust
 *
 * [30] 串联所有单词的子串
 */

// @lc code=start
impl Solution {
  use std::collections::HashMap;

fn find_substring(s: String, words: Vec<String>) -> Vec<usize> {
    let mut res = vec![];
    if s.is_empty() || words.is_empty() {
        return res;
    }

    let word_len = words[0].len();
    let word_cnt = words.len();
    let n = s.len();
    let target: HashMap<&String, i32> = words.iter().fold(HashMap::new(), |mut m, w| {
        *m.entry(w).or_insert(0) += 1;
        m
    });

    for off in 0..word_len {
        let mut left = off;
        let mut cnt = 0;
        let mut window = HashMap::new();

        for right in (off..n).step_by(word_len) {
            if right + word_len > n {
                break;
            }
            let w = &s[right..right + word_len].to_string();

            if !target.contains_key(w) {
                window.clear();
                cnt = 0;
                left = right + word_len;
                continue;
            }

            *window.entry(w.clone()).or_insert(0) += 1;
            cnt += 1;

            while window.get(w) > target.get(&w) {
                let lw = &s[left..left + word_len].to_string();
                *window.get_mut(lw).unwrap() -= 1;
                cnt -= 1;
                left += word_len;
            }

            if cnt == word_cnt as i32 {
                res.push(left);
            }
        }
    }
    res
}
}
// @lc code=end

