class Solution {
    public double myPow(double x, int n) {
        long a = n;

        if (a < 0) {
            return 1 / power(x, -a);
        } else {
            return power(x, a);
        }
    }

    private double power(double base, long a) {
        if (a == 0) {
            return 1.0;
        }

        double half = power(base, a / 2);

        if (a % 2 == 0) {
            return half * half;
        } else {
            return half * half * base;
        }
    }
}