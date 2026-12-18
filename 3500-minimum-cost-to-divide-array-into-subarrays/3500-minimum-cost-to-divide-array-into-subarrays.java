class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] a = new long[n + 1], b = new long[n + 1];
        for (int x = 0; x < n; x++) {
            a[x + 1] = a[x] + nums[x];
            b[x + 1] = b[x] + cost[x];
        }

        long[] ij = new long[n + 1];
        for (int x = n - 1; x >= 0; x--) {
            long best = Long.MAX_VALUE;
            for (int y = x + 1; y <= n; y++) {
                long v = a[y] * (b[y] - b[x]) + (long) k * (b[n] - b[x]) + ij[y];
                best = Math.min(best, v);
            }
            ij[x] = best;
        }
        return ij[0];
    }
}