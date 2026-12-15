import java.util.*;

class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] rupee = new int[amount + 1];
        Arrays.fill(rupee, amount + 1);  
        rupee[0] = 0;

        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a) {
                    rupee[a] = Math.min(rupee[a], rupee[a - coin] + 1);
                }
            }
        }
        return rupee[amount] > amount ? -1 : rupee[amount];
    }
}