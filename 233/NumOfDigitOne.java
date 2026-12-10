public class NumOfDigitOne {
    static class Solution {
        public int countDigitOne(int n) {
            int count = 0;
            for (long factor = 1; factor <= n; factor *= 10) {
                long lower = n - (n / factor) * factor;
                long curr = (n / factor) % 10;
                long higher = n / (factor * 10);
                if (curr == 0) count += higher * factor;
                else if (curr == 1) count += higher * factor + lower + 1;
                else count += (higher + 1) * factor;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.countDigitOne(13));
    }
}
