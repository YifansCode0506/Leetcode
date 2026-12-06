
// 暴力解
class Solution {
    public int maximumDifference(int[] nums) {
        int ans = -1;
        for(int i = 0; i < nums.length; i++){
            for(int j = i + 1; j < nums.length; j++){
                if(nums[i]<nums[j]){
                    ans = Math.max(ans,nums[j]-nums[i]);
                }
            }
        }
        return ans;
    }
}

// 枚举右，维护左
class Solution1 {
    public int maximumDifference(int[] nums) {
        int ans = 0;
        int preMin = Integer.MAX_VALUE;
        for (int x : nums) {
            ans = Math.max(ans, x - preMin); // 把 x 当作 nums[j]
            preMin = Math.min(preMin, x);    // 把 x 当作 nums[i]
        }
        return ans > 0 ? ans : -1;
    }
}