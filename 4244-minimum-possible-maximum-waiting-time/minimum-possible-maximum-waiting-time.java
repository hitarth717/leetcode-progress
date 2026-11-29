import java.util.HashMap;
import java.util.Map;

class Solution {
    private static final int INF = 1_000_000_000;

    private int[] demand;
    private Map<Long, int[]> memo;

    public int minMaxWaitingTime(int[] demand, int[] fuel) {
        if (demand == null || demand.length == 0 || fuel == null || fuel.length < 2) {
            return -1;
        }
        if (fuel[0] < demand[0] && fuel[1] < demand[0]) {
            return -1;
        }

        this.demand = demand;
        this.memo = new HashMap<>();

        int[] res = dfs(0, fuel[0], fuel[1], 0, 0);
        return res[0] == 0 ? -1 : res[1];
    }

    private int[] dfs(int idx, int left0, int left1, int wait0, int wait1) {
        if (idx == demand.length) {
            return new int[] {0, 0};
        }

        int need = demand[idx];
        boolean ok0 = left0 >= need;
        boolean ok1 = left1 >= need;
        if (!ok0 && !ok1) {
            return new int[] {0, 0};
        }

        long key = pack(idx, left0, left1, wait0, wait1);
        int[] cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        int bestCount = 0;
        int bestWait = INF;

        if (ok0) {
            int[] next = dfs(idx + 1, left0 - need, left1, need, Math.max(0, wait1 - wait0));
            int count = 1 + next[0];
            int worst = Math.max(wait0, next[1]);
            if (count > bestCount || (count == bestCount && worst < bestWait)) {
                bestCount = count;
                bestWait = worst;
            }
        }

        if (ok1) {
            int[] next = dfs(idx + 1, left0, left1 - need, Math.max(0, wait0 - wait1), need);
            int count = 1 + next[0];
            int worst = Math.max(wait1, next[1]);
            if (count > bestCount || (count == bestCount && worst < bestWait)) {
                bestCount = count;
                bestWait = worst;
            }
        }

        int[] ans = new int[] {bestCount, bestCount == 0 ? 0 : bestWait};
        memo.put(key, ans);
        return ans;
    }

    private long pack(int idx, int left0, int left1, int wait0, int wait1) {
        long k = idx;
        k = (k << 7) | (left0 & 0x7F);
        k = (k << 7) | (left1 & 0x7F);
        k = (k << 11) | (wait0 & 0x7FF);
        k = (k << 11) | (wait1 & 0x7FF);
        return k;
    }
}