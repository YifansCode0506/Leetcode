import java.util.HashSet;

class Solution {
    public int findMaxK(int[] nums) {
        int ans = -1;
        var s = new HashSet<Integer>();
        for (int x : nums) {
            if (s.contains(-x))
                ans = Math.max(ans, Math.abs(x));
            s.add(x);
        }
        return ans;
    }
}

// 暴力解：
class Solution1 {
    public int findMaxK(int[] nums) {
        int max = -1;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == -nums[j]) {
                    max = Math.max(max, Math.abs(nums[i]));
                }
            }
        }

        return max;
    }
}