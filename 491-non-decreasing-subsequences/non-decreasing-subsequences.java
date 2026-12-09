import java.util.*;

public class Solution {
    public List<List<Integer>> res = new ArrayList<>();
    public int[] path;

    public List<List<Integer>> findSubsequences(int[] nums) {
        path = new int[nums.length];
        dfs(nums, 0, 0);
        return res;
    }

    public void dfs(int[] nums, int start, int len) {
        if (len > 1) {
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < len; i++) list.add(path[i]);
            res.add(list);
        }

        boolean[] used = new boolean[201];

        for (int i = start; i < nums.length; i++) {
            int v = nums[i];
            if (used[v + 100] || (len > 0 && v < path[len - 1])) continue;
            used[v + 100] = true;
            path[len] = v;
            dfs(nums, i + 1, len + 1);
        }
    }
}