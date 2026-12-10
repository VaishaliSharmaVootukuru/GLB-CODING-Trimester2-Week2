public class MonkeyCollision {
    static class Solution {
        public int monkeyMove(int n) {
            long MOD = 1_000_000_007L;
            long res = 1, base = 2, exp = n;
            while (exp > 0) {
                if ((exp & 1) == 1) res = (res * base) % MOD;
                base = (base * base) % MOD;
                exp >>= 1;
            }
            return (int) ((res - 2 + MOD) % MOD);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.monkeyMove(3));
    }
}
