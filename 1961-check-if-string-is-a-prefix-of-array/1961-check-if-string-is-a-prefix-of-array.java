class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int a = 0;
        int n = s.length();

        for (String word : words) {
            int d = word.length();
            if (a + d > n || !s.startsWith(word, a)) {
                return false;
            }
            a += d;
            if (a == n) {
                return true;
            }
        }

        return false;
    }
}