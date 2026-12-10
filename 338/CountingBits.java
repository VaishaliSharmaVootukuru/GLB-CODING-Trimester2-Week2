import java.util.*;

public class CountingBits {
    static class Solution {
        public int[] countBits(int n) {
            int[] dp = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                dp[i] = dp[i >> 1] + (i & 1);
            }
            return dp;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(java.util.Arrays.toString(sol.countBits(5)));
    }
}
