class Solution {
    public String removeDuplicateLetters(String s) {
        int[] count = new int[26];
        boolean[] used = new boolean[26];
        char[] stack = new char[26];
        int top = 0;

        char[] arr = s.toCharArray();
        for (char c : arr) count[c - 'a']++;

        for (char c : arr) {
            count[c - 'a']--;
            if (used[c - 'a']) continue;

            while (top > 0 && stack[top - 1] > c && count[stack[top - 1] - 'a'] > 0) {
                used[stack[--top] - 'a'] = false;
            }

            stack[top++] = c;
            used[c - 'a'] = true;
        }

        return new String(stack, 0, top);
    }
}