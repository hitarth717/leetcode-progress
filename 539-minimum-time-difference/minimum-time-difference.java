import java.util.*;

class Solution {
    public int findMinDifference(List<String> timePoints) {
        if (timePoints.size() > 1440)
         return 0;

        int n = timePoints.size();
        int[] mins = new int[n];
        for (int i = 0; i < n; i++) {
            String t = timePoints.get(i);
            mins[i] = Integer.parseInt(t.substring(0, 2)) * 60
                    + Integer.parseInt(t.substring(3, 5));
        }

        Arrays.sort(mins);

        int best = mins[0] + 1440 - mins[n - 1];   
        for (int i = 1; i < n; i++) {
            best = Math.min(best, mins[i] - mins[i - 1]);
        }
        return best;
    }
}