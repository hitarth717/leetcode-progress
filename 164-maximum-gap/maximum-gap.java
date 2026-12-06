class Solution {
    public int maximumGap(int[] numbers) {
        int count = numbers.length;
        if (count < 2) return 0;

        int small = Integer.MAX_VALUE;
        int large = Integer.MIN_VALUE;
        for (int value : numbers) {
            small = Math.min(small, value);
            large = Math.max(large, value);
        }
        if (small == large) return 0;

        int minGap = (int) Math.ceil((double) (large - small) / (count - 1));
        int bwidth = Math.max(1, minGap);
        int total = (large - small) / bwidth + 1;

        int[] blow = new int[total];
        int[] bhigh = new int[total];
        Arrays.fill(blow, Integer.MAX_VALUE);
        Arrays.fill(bhigh, Integer.MIN_VALUE);

        for (int value : numbers) {
            int index = (value - small) / bwidth;
            blow[index] = Math.min(blow[index], value);
            bhigh[index] = Math.max(bhigh[index], value);
        }

        int maxGap = 0;
        int prevHigh = small;
        for (int i = 0; i < total; i++) {
            if (blow[i] == Integer.MAX_VALUE) continue;
            maxGap = Math.max(maxGap, blow[i] - prevHigh);
            prevHigh = bhigh[i];
        }
        return maxGap;
    }
}