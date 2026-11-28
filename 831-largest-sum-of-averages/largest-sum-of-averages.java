class Solution {
    private int[] prefix;
    private int length;

    public double largestSumOfAverages(int[] nums, int k) {
        this.length = nums.length;
        this.prefix = new int[length + 1];
        for (int i = 0; i < length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        double[] dp = new double[length];
        for (int start = 0; start < length; start++) {
            dp[start] = average(start, length);
        }

        for (int groups = 2; groups <= k; groups++) {
            int maxStart = length - groups;
            for (int start = 0; start <= maxStart; start++) {
                double bestForStart = 0.0;
                int latestCut = length - groups + 1;
                for (int cut = start + 1; cut <= latestCut; cut++) {
                    double candidate = average(start, cut) + dp[cut];
                    if (candidate > bestForStart) {
                        bestForStart = candidate;
                    }
                }
                dp[start] = bestForStart;
            }
        }

        return dp[0];
    }

    private double average(int start, int end) {
        long sum = (long) prefix[end] - prefix[start];
        return (double) sum / (end - start);
    }
}