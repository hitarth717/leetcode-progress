class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        int[] see = new int[s2.length()];
        int[] count = new int[s2.length()];
        Arrays.fill(see, -1);

        int pos = 0;
        int total = 0;

        for (int i = 0; i < n1; i++) {
            if (see[pos] == -1) {
                see[pos] = i;
                count[pos] = total;
            } else {
                int start = i - see[pos];
                int gain = total - count[pos];
                int skip = (n1 - i) / start;
                total += skip * gain;
                i += skip * start;
                if (i >= n1) break;
            }

            for (char c : s1.toCharArray()) {
                if (c == s2.charAt(pos)) {
                    pos++;
                    if (pos == s2.length()) {
                        pos = 0;
                        total++;
                    }
                }
            }
        }

        return total / n2;
    }
}