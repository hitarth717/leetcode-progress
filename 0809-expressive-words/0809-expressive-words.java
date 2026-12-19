class Solution {
    public int expressiveWords(String s, String[] words) {
        int count = 0;
        for (String word : words) {
            if (isStretchy(s, word)) {
                count++;
            }
        }
        return count;
    }

    private boolean isStretchy(String s, String word) {
        int a = 0, b = 0;
        int n = s.length(), m = word.length();

        while (a < n && b < m) {
            if (s.charAt(a) != word.charAt(b)) {
                return false;
            }

            char c = s.charAt(a);
            int slen = 0;
            while (a < n && s.charAt(a) == c) {
                a++;
                slen++;
            }

            int wlen = 0;
            while (b < m && word.charAt(b) == c) {
                b++;
                wlen++;
            }

            if (slen < wlen) {
                return false;
            }
            if (slen > wlen && slen < 3) {
                return false;
            }
        }

        return a == n && b == m;
    }
}