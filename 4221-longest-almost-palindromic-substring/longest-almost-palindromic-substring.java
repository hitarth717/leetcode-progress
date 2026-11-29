class Solution {
    public int almostPalindromic(String s) {
        if (s == null || s.length() < 2) {
            return 0;
        }

        int n = s.length();
        char[] chars = s.toCharArray();
        int a = 0;

        for (int i = 0; i < n; i++) {
            a = Math.max(a, direction(chars, n, i, i));
            a = Math.max(a, direction(chars, n, i, i + 1));
        }

        return a;
    }

    private int direction(char[] s, int n, int left, int right) {
        while (left >= 0 && right < n && s[left] == s[right]) {
            left--;
            right++;
        }

        int leftLen = big(s, n, left - 1, right);
        int rightLen = big(s, n, left, right + 1);
        int len = Math.max(leftLen, rightLen);

        return Math.min(n, len);
    }

    private int big(char[] s, int n, int left, int right) {
        while (left >= 0 && right < n && s[left] == s[right]) {
            left--;
            right++;
        }
        return right - left - 1;
    }
}