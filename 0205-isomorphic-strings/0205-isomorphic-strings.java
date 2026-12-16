class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] wordS = new int[256];
        int[] wordT = new int[256];

        for (int i = 0; i < s.length(); i++) {
            char first = s.charAt(i);
            char second = t.charAt(i);

            if (wordS[first] != wordT[second]) {
                return false;
            }

            wordS[first] = i + 1;
            wordT[second] = i + 1;
        }

        return true;
    }
}