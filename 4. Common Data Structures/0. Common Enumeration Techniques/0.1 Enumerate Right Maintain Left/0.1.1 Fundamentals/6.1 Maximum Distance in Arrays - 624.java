import java.util.List;

// 暴力解
class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int ans = 0;

        for (int i = 0; i < arrays.size(); i++) {
            for (int j = i + 1; j < arrays.size(); j++) {

                List<Integer> A = arrays.get(i);
                List<Integer> B = arrays.get(j);

                int minA = A.get(0);
                int maxA = A.get(A.size() - 1);

                int minB = B.get(0);
                int maxB = B.get(B.size() - 1);

                int distance = Math.max(
                    maxA - minB,
                    maxB - minA
                );

                ans = Math.max(ans, distance);
            }
        }

        return ans;
    }
}

// 优化
class Solution1 {
    public int maxDistance(List<List<Integer>> arrays) {
        int ans = 0;

        int mn = arrays.get(0).get(0);
        int mx = arrays.get(0).get(
            arrays.get(0).size() - 1
        );

        for (int i = 1; i < arrays.size(); i++) {
            List<Integer> A = arrays.get(i);

            int first = A.get(0);
            int last = A.get(A.size() - 1);

            // 计算当前数组与历史数组之间的最大距离
            ans = Math.max(ans, last - mn);
            ans = Math.max(ans, mx - first);

            // 更新历史最小值和最大值
            mn = Math.min(mn, first);
            mx = Math.max(mx, last);
        }

        return ans;
    }
}

// 灵神
class Solution3 {
    public int maxDistance(List<List<Integer>> arrays) {
        int ans = 0;
        int mn = Integer.MAX_VALUE / 2; // 防止减法溢出
        int mx = Integer.MIN_VALUE / 2;
        for (List<Integer> a : arrays) {
            int x = a.get(0);
            int y = a.get(a.size() - 1);
            ans = Math.max(ans, Math.max(y - mn, mx - x));
            mn = Math.min(mn, x);
            mx = Math.max(mx, y);
        }
        return ans;
    }
}