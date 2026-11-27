class Solution {
    int diameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        checkHeight(root);
        return diameter;
        
    }

    public int checkHeight(TreeNode root){
        if(root == null){
            return 0;
        }
        int leftHeight = checkHeight(root.left);

        int rightHeight = checkHeight(root.right);
        diameter=Math.max(diameter,rightHeight+leftHeight);

        return Math.max(leftHeight, rightHeight) + 1;

    }
}