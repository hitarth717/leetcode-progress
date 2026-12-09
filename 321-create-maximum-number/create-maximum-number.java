class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] best = new int[k];

        for (int i = 0; i <= k; i++) {
            if (i > nums1.length || k - i > nums2.length) continue;

            int[] cur = merge(pick(nums1, i), pick(nums2, k - i));

            if (bigger(cur, 0, best, 0)) {
                best = cur;
            }
        }

        return best;
    }

    private int[] pick(int[] nums, int len) {
        int[] st = new int[len];
        int top = 0;
        int drop = nums.length - len;

        for (int num : nums) {
            while (drop > 0 && top > 0 && st[top - 1] < num) {
                top--;
                drop--;
            }
            if (top < len) {
                st[top++] = num;
            } else {
                drop--;
            }
        }

        return st;
    }

    private int[] merge(int[] a, int[] b) {
        int[] res = new int[a.length + b.length];
        int i = 0, j = 0;

        for (int p = 0; p < res.length; p++) {
            res[p] = bigger(a, i, b, j) ? a[i++] : b[j++];
        }

        return res;
    }

    private boolean bigger(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length) {
            if (a[i] != b[j]) return a[i] > b[j];
            i++;
            j++;
        }
        return i < a.length;
    }
}