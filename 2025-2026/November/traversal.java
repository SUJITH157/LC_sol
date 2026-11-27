class Solution {
    List<List<Integer>> treeTraversal(TreeNode root) {
        //your code goes here
        ArrayList<List<Integer>> ans = new ArrayList<>();

        ans.add(new ArrayList<>()); 
        ans.add(new ArrayList<>()); 
        ans.add(new ArrayList<>()); 

        helper1(root,ans.get(0));
        helper2(root,ans.get(1));
        helper3(root,ans.get(2));
        return ans;
    }

    public void helper1(TreeNode root,ArrayList<Integer> ans){
        if(root == null){
            return;
        }

        helper1(root.left,ans);
        ans.get(0).add(root.data);
        helper1(root.right,ans);

    }

    public void helper2(TreeNode root,ArrayList<Integer> ans){
        if(root == null){
            return;
        }
        ans.get(1).add(root.data);
        helper2(root.left,ans);
        helper2(root.right,ans);

    }
    public void helper3(TreeNode root,ArrayList<Integer> ans){
        if(root == null){
            return;
        }
        
        helper3(root.left,ans);
        helper3(root.right,ans);
        ans.get(2).add(root.data);

    }
}