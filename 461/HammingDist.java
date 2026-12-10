public class HammingDist {
    static class Solution {
        public int hammingDistance(int x, int y) {
            return Integer.bitCount(x ^ y);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.hammingDistance(1, 4));
    }
}
