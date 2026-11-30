// 暴力破解

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        int[] ans = new int[]{-1, -1};
        int maxProduct = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {

                int num = nums[i] * nums[j];

                if (nums[i] + nums[j] == target
                        && nums[i] != nums[j]
                        && num > maxProduct) {

                    maxProduct = num;

                    if (nums[i] > nums[j]) {
                        ans = new int[]{i, j};
                    } else {
                        ans = new int[]{j, i};
                    }
                }
            }
        }

        return ans;
    }
}

class Solution1 {
    public int[] maxProductPair(int[] nums, int target) {
        Map<Integer, Integer> pos = new HashMap<>();
        int bestI = -1;
        int bestJ = -1;
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            if (x * 2 == target) { // x = target-x
                continue;
            }
            Integer j = pos.get(target - x);
            if (j != null && (bestI < 0 || x * (target - x) > nums[bestI] * (target - nums[bestI]))) { // 也可以比谁离 target/2 更近
                bestI = i;
                bestJ = j;
            }
            pos.put(x, i);
        }

        if (bestI >= 0 && nums[bestI] < nums[bestJ]) {
            // 保证 nums[bestI] > nums[bestJ]
            int tmp = bestI;
            bestI = bestJ;
            bestJ = tmp;
        }
        return new int[]{bestI, bestJ};
    }
}

class Solution2 {
    public int[] maxProductPair(int[] nums, int target) {

        Map<Integer, Integer> pos = new HashMap<>();

        int[] ans = {-1, -1};
        int maxProduct = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {

            int x = nums[i];
            int y = target - x;

            if (x == y) {
                continue;
            }

            if (pos.containsKey(y)) {

                int j = pos.get(y);
                int product = x * y;

                if (product > maxProduct) {

                    maxProduct = product;

                    if (x > y) {
                        ans[0] = i;
                        ans[1] = j;
                    } else {
                        ans[0] = j;
                        ans[1] = i;
                    }
                }
            }

            pos.put(x, i);
        }

        return ans;
    }
}