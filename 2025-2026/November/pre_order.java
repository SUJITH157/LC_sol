class Solution {
    public List<Integer> preorder(TreeNode root) {
        ArrayList<Integer> ans = new ArrayList<>();
        helper(root, ans);
        return ans;
    }

    public void helper(TreeNode root, List<Integer> ans) {
        if (root == null) {
            return;
        }
        ans.add(root.data);
        helper(root.left, ans);
        helper(root.right, ans);
    }
}
