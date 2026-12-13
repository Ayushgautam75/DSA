class Solution {
    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root); // Added missing call to update diameter
        return diameter;
    }

    public int height(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = height(root.left); // Fixed typo: 'roo' -> 'root'
        int right = height(root.right);
        diameter = Math.max(diameter, left + right);
        return 1 + Math.max(left, right); // Fixed typo: 'MAth' -> 'Math'
    }
}
