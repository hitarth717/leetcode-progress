class Solution {
    public boolean isSubsequence(String s, String t) {
        int x = 0, y = 0;
        int c = s.length(), d = t.length();

        while (x < c && y < d) {
            if (s.charAt(x) == t.charAt(y)) {
                x++;
            }
            y++;
        }

        return x == c;
    }
}