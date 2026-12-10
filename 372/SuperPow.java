public class SuperPow {
    static class Solution {
        public int superPow(int a, int[] b) {
            int MOD = 1337;
            int res = 1;
            a %= MOD;
            for (int digit : b) {
                res = (modPow(res, 10, MOD) * modPow(a, digit, MOD)) % MOD;
            }
            return res;
        }

        private int modPow(int base, int exp, int mod) {
            int res = 1;
            base %= mod;
            while (exp > 0) {
                if ((exp & 1) == 1) res = (res * base) % mod;
                base = (base * base) % mod;
                exp >>= 1;
            }
            return res;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.superPow(2, new int[]{1, 0}));
    }
}
