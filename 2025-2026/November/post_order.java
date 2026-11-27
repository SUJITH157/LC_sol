class Solution {
    public List<Integer> postorder(TreeNode root) {
        //your code goes here
        ArrayList<Integer> ans = new ArrayList<>();
        helper(root, ans);
        return ans;
    }

    public void helper(TreeNode root,List<Integer> ans){
        if(root == null){
            return;
        }

        helper(root.left,ans);
        helper(root.right,ans);
        ans.add(root.data);

    }
}