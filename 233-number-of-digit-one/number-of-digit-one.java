class Solution {
    public int countDigitOne(int n) {
        if (n <= 0) {
            return 0;
        }

        int count = 0;
        long b = 1;

        while (b <= n) {
            long high = n / (b * 10);
            long curr = (n / b) % 10;
            long low = n % b;

            count += high * b;

            if (curr == 1) {
                count += low + 1;
            } else if (curr > 1) {
                count += b;
            }

            b *= 10;
        }

        return count;
    }
}