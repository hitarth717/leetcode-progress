import java.util.Arrays;

class Solution {
    public int reversePairs(int[] nums) {
        int a = nums.length;
        int[] yz = nums.clone();
        Arrays.sort(yz);
        int[] bit = new int[a + 1];
        int count = 0;

        for (int index = a - 1; index >= 0; index--) {
            int x = nums[index];

            int lo = 0, hi = a;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (2L * yz[mid] < x) lo = mid + 1;
                else hi = mid;
            }
            for (int p = lo; p > 0; p -= p & -p) count += bit[p];

            lo = 0;
            hi = a;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (yz[mid] < x) lo = mid + 1;
                else hi = mid;
            }
            for (int p = lo + 1; p <= a; p += p & -p) bit[p]++;
        }

        return count;
    }
}