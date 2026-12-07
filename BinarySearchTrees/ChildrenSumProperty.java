
/*
Problem: Children Sum Property

Description:
Check whether a binary tree satisfies the Children Sum Property.
For every non-leaf node, its value must be equal to the sum of its left and right children's values.
If a child is null, consider its value as 0.

Approach: DFS (Recursion)

Explanation:
1. If the current node is null, return true.
2. If the current node is a leaf node, return true because leaf nodes automatically satisfy the property.
3. Calculate the sum of the left and right children's values.
4. If the sum is not equal to the current node's value, return false.
5. Recursively check the left and right subtrees.
6. Return true only if both subtrees satisfy the property.

Time Complexity: O(N)
Space Complexity: O(H) - Recursion Stack
*/
package BinarySearchTrees;
class ChildrenSumProperty {

    // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public boolean helper(TreeNode root) {
        if(root == null) return true;
        if(root.left == null && root.right == null) return true;    // Leaf nodes automatically satisfy the property

        int sum = 0;

        if(root.left != null) sum += root.left.val;
        if(root.right != null) sum += root.right.val;

        if(sum != root.val) return false;
        return helper(root.left) && helper(root.right);
    }

    public boolean checkChildrenSum(TreeNode root) {
        return helper(root);
    }
}
