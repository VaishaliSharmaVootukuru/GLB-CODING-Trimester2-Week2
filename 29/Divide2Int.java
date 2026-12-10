public class Divide2Int {
    static class Solution {
        public int divide(int dividend, int divisor) {
            if (dividend == Integer.MIN_VALUE && divisor == -1) {
                return Integer.MAX_VALUE;
            }
            boolean negative = (dividend < 0) ^ (divisor < 0);
            long a = dividend < 0 ? -(long) dividend : dividend;
            long b = divisor < 0 ? -(long) divisor : divisor;
            int quotient = 0;
            for (int i = 31; i >= 0; i--) {
                if ((a >> i) >= b) {
                    quotient += 1 << i;
                    a -= b << i;
                }
            }
            return negative ? -quotient : quotient;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.divide(10, 3));
    }
}
