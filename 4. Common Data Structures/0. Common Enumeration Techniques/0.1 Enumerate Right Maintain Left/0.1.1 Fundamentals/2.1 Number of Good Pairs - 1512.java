import java.util.HashMap;
import java.util.Map;


// 计数数组解法
class Solution {
    public int numIdenticalPairs(int[] nums) {
        int ans = 0;

        int[] cnt = new int[101];
        for(int x : nums){
                // 它相当于：
                // for (int j = 0; j < nums.length; j++) {
                //     int x = nums[j];
                // }
            ans += cnt[x];
            cnt[x]++;
        }
        return ans;
    }
}

// 普通 for 循环：通过下标访问数组元素。
// 增强 for 循环：直接获取数组元素。


// HashMap
class Solution1 {
    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int ans = 0;

        for (int x : nums) {
            ans += map.getOrDefault(x, 0);
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        return ans;
    }
}

// 暴力解法
class Solution2 {
    public int numIdenticalPairs(int[] nums) {
        int count = 0;

        for(int i = 0; i < nums.length; i++){
            // 上一道「两数之和」题目保证存在一个有效答案，因此可以通过 return 提前结束循环。
            //但这道题要求统计所有符合条件的数对，所以需要设置循环边界，完整遍历数组。
            for(int j = i + 1; j < nums.length; j++){
                if(nums[i] == nums[j]){
                    count ++;
                    }
                }
            }
        return count;
    }
}