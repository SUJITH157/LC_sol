class Solution {
    public boolean isSymmetric(TreeNode root) {
        return isSymmetry(root.left,root.right) || root == null;
    }

    public boolean isSymmetry(TreeNode left,TreeNode right){
        if(left == null || right == null){
            return left == right;
        }
        if(right.val != left.val){
            return false;
        }
        return isSymmetry(left.left,right.right) && isSymmetry(left.right,right.left);


    }

}