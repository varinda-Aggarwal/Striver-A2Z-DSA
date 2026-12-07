
/*
Problem: Count Complete Tree Nodes (LeetCode 222)
Description: Given the root of a complete binary tree, return the total number of nodes in the tree.

Approach: Optimized (Using Left Height and Right Height)

Explanation:
1. Calculate the leftmost height and rightmost height of the current subtree.
2. If both heights are equal, the subtree is a perfect binary tree. Number of nodes = 2^height - 1.
3. If heights are different, recursively count the nodes in the left and right subtrees.
4. Add 1 for the current root node.

Time Complexity: O(log² N)
Space Complexity: O(log N) - Recursion Stack
*/
package BinarySearchTrees;
public class CountCompleteTreeNodes {

    // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public int leftHeight(TreeNode root) {
        TreeNode curr = root;
        int height = 0;
        while(curr != null) {
            height++;
            curr = curr.left;
        }
        return height;
    }

    public int rightHeight(TreeNode root) {
        TreeNode curr = root;
        int height = 0;
        while(curr != null) {
            height++;
            curr = curr.right;
        }
        return height;
    }

    public int countNodes(TreeNode root) {
        if(root == null) return 0;

        int left = leftHeight(root);
        int right = rightHeight(root);

        // If both heights are equal, the subtree is perfect
        if(left == right) {
            return (int)Math.pow(2, left) - 1;
        }

        return 1 + countNodes(root.left) + countNodes(root.right);   // Otherwise, count nodes in both subtrees
    }
}
