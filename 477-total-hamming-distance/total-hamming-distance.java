class Solution {
    public int totalHammingDistance(int[] nums) {
        int n = nums.length;
        int dist = 0;

        for (int i = 0; i < 32; i++) {
            int ones = 0;
            for (int x : nums) {
                ones += (x >> i) & 1;
            }
            dist += ones * (n - ones);
        }
        return dist;
    }
}