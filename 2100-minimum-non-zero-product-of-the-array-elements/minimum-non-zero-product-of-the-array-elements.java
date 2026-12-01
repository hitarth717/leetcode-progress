class Solution {
    private static final long MOD = 1_000_000_007L;

    public int minNonZeroProduct(int p) {
        long up = (1L << p) - 1;       
        long down = up - 1;            
        long pairs = (1L << (p - 1)) - 1; 

        return (int) (up % MOD * power(down % MOD, pairs) % MOD);
    }

    private long power(long down, long exp) {
        long result = 1;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = result * down % MOD;
            }
            down = down * down % MOD;
            exp >>= 1;
        }
        return result;
    }
}