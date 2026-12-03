class Solution {
    public int strStr(String haystack, String needle) {
        int haystackLength = haystack.length();
        int needleLength = needle.length();

        for (int windowStart = 0; windowStart <= haystackLength - needleLength; windowStart++) {
            int matchedCount = 0;

            while (matchedCount < needleLength
                    && haystack.charAt(windowStart + matchedCount) == needle.charAt(matchedCount)) {
                matchedCount++;
            }

            if (matchedCount == needleLength) {
                return windowStart;
            }
        }

        return -1;
    }
}