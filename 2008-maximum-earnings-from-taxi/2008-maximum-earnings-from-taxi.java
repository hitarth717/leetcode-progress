class Solution {
    public long maxTaxiEarnings(int n, int[][] rides) {
        List<int[]>[] stop = new List[n + 1];
        for (int i = 0; i <= n; i++) 
        stop[i] = new ArrayList<>();
        for (int[] r : rides) 
        stop[r[1]].add(r);

        long[] taxi = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            taxi[i] = taxi[i - 1];

            for (int[] r : stop[i]) {
                int pickup = r[0];
                int tip = r[2];
                taxi[i] = Math.max(taxi[i], taxi[pickup] + (i - pickup) + tip);
            }
        }
        return taxi[n];
    }
}