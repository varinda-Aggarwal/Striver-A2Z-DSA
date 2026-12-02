
/*
Problem: Same Tree (LeetCode 100)
Description: Given the roots of two binary trees, determine whether both trees are structurally identical and have the same node values.

Two binary trees are considered the same if:
1. Both trees have the same structure.
2. Corresponding nodes have the same values.

Example:
Input:
p = [1,2,3]
q = [1,2,3]

Output: true

Approach: Recursive DFS

Explanation:
1. If both nodes are null, they are identical. Return true.
2. If one node is null and the other is not, their structures are different. Return false.
3. If the values of corresponding nodes are different, return false.
4. Recursively compare the left subtrees of both trees.
5. Recursively compare the right subtrees of both trees.
6. Both subtrees must be identical for the trees to be considered the same.

Time Complexity: O(n)
Space Complexity: O(h)

n = Number of nodes (assuming both trees have the same size)
h = Maximum recursion depth
*/

package BinarySearchTrees;
public class IsSameTree {
    
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        // Both nodes are null
        if (p == null && q == null) return true;

        // One node is null and the other is not
        if (p == null || q == null) return false;

        // Check whether corresponding node values are equal
        if (p.val != q.val) return false;

        // Recursively compare left and right subtrees
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
