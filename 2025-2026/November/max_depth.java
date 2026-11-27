class Solution {
    public int maxDepth(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        int depth = helper(root,0,ans);
        return depth;
        
    }

    public int helper(TreeNode root,int level,List<List<Integer>> ans){
        
        if (root == null) {
            return level;
        }
        if (ans.size() == level) {
            ans.add(new ArrayList<>());
        }
        int right_depth = helper(root.left, level + 1, ans);
        int left_depth = helper(root.right, level + 1, ans);

        return Math.max(left_depth,right_depth);
    }
}