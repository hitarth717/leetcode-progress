class Solution {
    public int bulbSwitch(int n) {
        int bulbon = 0;

        for ( int a = 1; n >= a * a ; a++) {
            bulbon++;
        }

        return bulbon;
    }
}