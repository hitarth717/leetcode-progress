class Solution {
    public String minWindow(String text, String target) {
        if (text.length() < target.length()) return "";

        int[] need = new int[128];
        for (char ch : target.toCharArray()) {
            need[ch]++;
        }

        int missing = target.length();
        int left = 0;
        int minStart = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < text.length(); right++) {
            char in = text.charAt(right);

            if (need[in] > 0) {
                missing--;
            }
            need[in]--;

            while (missing == 0) {
                int len = right - left + 1;
                if (len < minLen) {
                    minLen = len;
                    minStart = left;
                }

                char out = text.charAt(left);
                need[out]++;
                if (need[out] > 0) {
                    missing++;
                }
                left++;
            }
        }

        if (minLen == Integer.MAX_VALUE) return "";
        return text.substring(minStart, minStart + minLen);
    }
}