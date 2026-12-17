class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int top = 1;
        int bottom = 1;
        int best = 1;

        for (int x = 1; x < arr.length; x++) {
            if (arr[x] > arr[x - 1]) {
                top = bottom + 1;
                bottom = 1;
            } else if (arr[x] < arr[x - 1]) {
                bottom = top + 1;
                top = 1;
            } else {
                top = 1;
                bottom = 1;
            }

            best = Math.max(best, Math.max(top, bottom));
        }

        return best;
    }
}