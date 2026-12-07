
package BinarySearchTrees;

/*
Problem: Subtree of Another Tree (LeetCode 572)
Description: Given the roots of two binary trees root and subRoot, return true if subRoot is a subtree of root, otherwise return false. A subtree of a binary tree consists of a node and all its descendants.

Approach: DFS + Recursion (Same Tree)

Explanation:
1. Use isSubtree() to traverse every node of the main tree.
2. If the current node is null, return false because subRoot is non-null.
3. If the current node's value matches the subRoot's value, call isSame() to check whether both trees are identical.
4. In isSame():
   - If both nodes are null, return true.
   - If only one node is null, return false.
   - If their values are different, return false.
   - Otherwise, recursively compare their left and right subtrees.
5. If the current subtree is not identical, recursively search in the left and right subtrees of the main tree.
6. If a matching subtree is found anywhere, return true. Otherwise, return false.

Time Complexity: O(N * M) - Worst case
Space Complexity: O(H1 + H2) - Recursion Stack
*/

class SubtreeOfAnotherTree {

     // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Check whether two trees are identical
    public boolean isSame(TreeNode root, TreeNode subRoot) {
        if(root == null && subRoot == null) return true;
        if(root == null || subRoot == null) return false;
        if(root.val != subRoot.val) return false;

        return isSame(root.left, subRoot.left) && isSame(root.right, subRoot.right);
    }

    // Check whether subRoot exists inside root
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root == null) return false;

        // Check whether the current subtree matches
        if(root.val == subRoot.val && isSame(root, subRoot)) return true;

        // Search in left and right subtrees
        if(isSubtree(root.left, subRoot)) return true;
        if(isSubtree(root.right, subRoot)) return true;
        return false;
    }
}
