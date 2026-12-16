class Solution {
    public String reverseVowels(String s) {
        char[] word = s.toCharArray();
        String vowels = "aeiouAEIOU";

        int start = 0;
        int end = word.length - 1;

        while (start < end) {
            if (vowels.indexOf(word[start]) == -1) {
                start++;
            } else if (vowels.indexOf(word[end]) == -1) {
                end--;
            } else {
                char temp = word[start];
                word[start] = word[end];
                word[end] = temp;
                start++;
                end--;
            }
        }

        return new String(word);
    }
}