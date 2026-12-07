class Solution {
    public int longestSubstring(String s, int k) {
        char[] a = s.toCharArray();
        int n = a.length;

        boolean[] seen = new boolean[26];
        int maxU = 0;
        for (char c : a) {
            if (!seen[c - 'a']) {
                seen[c - 'a'] = true;
                maxU++;
            }
        }

        int ans = 0;

        for (int t = 1; t <= maxU; t++) {
            int[] f = new int[26];
            int u = 0, b = 0, l = 0;

            for (int r = 0; r < n; r++) {
                int i = a[r] - 'a';
                if (f[i]++ == 0) 
                u++;
                if (f[i] == k) 
                b++;

                while (u > t) {
                    int j = a[l++] - 'a';
                    if (f[j] == k)
                     b--;
                    if (--f[j] == 0) 
                     u--;
                }

                if (u == t && b == t)
                 ans = Math.max(ans, r - l + 1);
            }
        }

        return ans;
    }
}