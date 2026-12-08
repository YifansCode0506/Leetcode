// 暴力解：
class Solution {
    public int minAbsoluteDifference(int[] nums) {
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == 1 && nums[j] == 2) {
                    ans = Math.min(ans, Math.abs(i - j));
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
// 如果直接使用：
// for (int j = i + 1; j < nums.length; j++)
// 同时只判断 nums[i] == 1 && nums[j] == 2，就会遗漏数字 2 在数字 1 左边的情况。


// 一次遍历优化
class Solution1 {
    public int minAbsoluteDifference(int[] nums) {
        int ans = Integer.MAX_VALUE;
        int last1 = -1;
        int last2 = -1;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                if (last2 != -1) {
                    ans = Math.min(ans, i - last2);
                }

                last1 = i;

            } else if (nums[i] == 2) {
                if (last1 != -1) {
                    ans = Math.min(ans, i - last1);
                }

                last2 = i;
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}

class Solution2 {
    public int minAbsoluteDifference(int[] nums) {
        int n = nums.length;
        int ans = n;
        // last[x] 表示 x+1 上一次出现的位置
        int[] last = {-n, -n}; // i - (-n) >= n，不会让 ans 变小

        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            if (x > 0) {
                // 如果 x 是 1，那么找上一个 2 的位置
                // 如果 x 是 2，那么找上一个 1 的位置
                x--;
                ans = Math.min(ans, i - last[x ^ 1]);
                last[x] = i;
            }
        }

        return ans == n ? -1 : ans;
    }
}