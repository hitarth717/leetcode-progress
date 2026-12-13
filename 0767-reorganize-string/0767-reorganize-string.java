class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        int[] a = new int[123];
        char ch = 'a';

        for (char c : s.toCharArray()) {
            a[c]++;
            if (a[c] > a[ch]) ch = c;
        }

        if (a[ch] > (n + 1) / 2) return "";

        char[] result = new char[n];
        int index = 0;

        while (a[ch] > 0) {
            result[index] = ch;
            index += 2;
            a[ch]--;
        }

        for (char c = 'a'; c <= 'z'; c++) {
            while (a[c] > 0) {
                if (index >= n) index = 1;
                result[index] = c;
                index += 2;
                a[c]--;
            }
        }

        return new String(result);
    }
}