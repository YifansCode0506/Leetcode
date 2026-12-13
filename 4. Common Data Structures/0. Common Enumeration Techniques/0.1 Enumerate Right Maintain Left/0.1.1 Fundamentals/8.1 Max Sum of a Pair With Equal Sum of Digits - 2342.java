import java.util.Arrays;

class Solution {
    public int maximumSum(int[] nums) {
        int ans = -1;
        int[] mx = new int[82];

        for (int num : nums) {

            int s = digitSum(num);

            // 判断之前是否存在数位和相同的数字
            if (mx[s] != 0) {
                // 通过数位和找到对应的位置，计算最大和
                ans = Math.max(ans, mx[s] + num);
            }

            // 更新该数位和对应的最大数字
            mx[s] = Math.max(mx[s], num);
        }

        return ans;
    }

    private int digitSum(int num) {
        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }

        return sum;
    }
}

// 灵神解法
class Solution1 {
    public int maximumSum(int[] nums) {
        int ans = -1;

        int[] mx = new int[82]; // 至多 9 个 9 相加
        Arrays.fill(mx, Integer.MIN_VALUE);

        for (int num : nums) { // 枚举 num = nums[j]
            int s = 0; // num 的数位和

            // 1. 计算当前数字的数位和
            for (int x = num; x > 0; x /= 10) { // 枚举 num 的每个数位
                s += x % 10;
            }

            // 2. 通过数位和找到对应的位置，计算最大和
            ans = Math.max(ans, mx[s] + num); // 左边找一个数位和也为 s 的最大的 nums[i]
            // 3. 更新对应位置的最大数字
            mx[s] = Math.max(mx[s], num); // 维护数位和等于 s 的最大元素
        }

        return ans;
    }
}