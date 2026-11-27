class Solution {
    public List<Integer> inorder(TreeNode root) {
        ArrayList<Integer> ans = new ArrayList<>();

        helper(root, ans);

        return ans;
    }

    public void helper(TreeNode root, List<Integer> ans) {
        if (root == null) {
            return;
        }

        helper(root.left, ans);

        ans.add(root.data);

        helper(root.right, ans);
    }
}
