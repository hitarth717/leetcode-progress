class Solution {
  private static final int MOD = 1_000_000_007;
     public int maxSumMinProduct(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        Deque<Integer> stack = new ArrayDeque<>();
        long maxProduct = 0;

        for (int i = 0; i <= n; i++) {
            int current = (i == n) ? 0 : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] >= current) {
                int minIndex = stack.pop();
                int left = stack.isEmpty() ? 0 : stack.peek() + 1;
                long sum = prefix[i] - prefix[left];
                maxProduct = Math.max(maxProduct, (long) nums[minIndex] * sum);
            }
            stack.push(i);
        }

        return (int) (maxProduct % MOD);
    }
}