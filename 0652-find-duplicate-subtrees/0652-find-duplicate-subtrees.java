/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public Map<String, Integer> map = new HashMap<>();
    public List<TreeNode> ans = new ArrayList<>();

    public String helper(TreeNode root) {
        if (root == null) 
        return "N";

        String s = root.val + "," + helper(root.left) + "," + helper(root.right);

        map.put(s, map.getOrDefault(s, 0) + 1);

        if (map.get(s) == 2) {
            ans.add(root);
        }

        return s;
    }

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        helper(root);
        return ans;
    }
}