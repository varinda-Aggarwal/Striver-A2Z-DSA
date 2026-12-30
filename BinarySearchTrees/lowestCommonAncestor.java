/*
Problem: Lowest Common Ancestor of a Binary Tree (LeetCode 236)

Given a binary tree, find the lowest common ancestor (LCA)
of two given nodes p and q.

Approach 1: Brute Force - Using Root-to-Node Paths

Explanation:
1. Find the path from root to p and store it in list1.
2. Find the path from root to q and store it in list2.
3. Compare both paths from the beginning.
4. The last common node in both paths is the LCA.

Time Complexity: O(N)
Space Complexity: O(H) for path lists and recursion stack.


Approach 2: Optimal - Single DFS Traversal

Explanation:
1. If root is null, p, or q, return root.
2. Recursively search for p and q in left and right subtrees.
3. If both left and right return non-null, current root is the LCA.
4. If only one side returns non-null, return that node.
5. Otherwise, return null.

Time Complexity: O(N)
Space Complexity: O(H) for recursion stack.
*/

package BinarySearchTrees;
import java.util.ArrayList;

public class lowestCommonAncestor {
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Approach 1: Brute Force

    public boolean helper1(TreeNode root, int p, ArrayList<TreeNode> list1) {
        if (root == null) return false;

        list1.add(root);

        if (root.val == p) return true;

        if (helper1(root.left, p, list1)) return true;
        if (helper1(root.right, p, list1)) return true;

        list1.remove(list1.size() - 1);
        return false;
    }

    public boolean helper2(TreeNode root, int q, ArrayList<TreeNode> list2) {
        if (root == null) return false;

        list2.add(root);

        if (root.val == q) return true;

        if (helper2(root.left, q, list2)) return true;
        if (helper2(root.right, q, list2)) return true;

        list2.remove(list2.size() - 1);
        return false;
    }

    public TreeNode lowestCommonAncestorBrute(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return null;

        ArrayList<TreeNode> list1 = new ArrayList<>();
        ArrayList<TreeNode> list2 = new ArrayList<>();

        helper1(root, p.val, list1);
        helper2(root, q.val, list2);

        TreeNode ans = null;

        for (int i = 0; i < Math.min(list1.size(), list2.size()); i++) {
            if (list1.get(i).equals(list2.get(i))) {
                ans = list1.get(i);
            } else {
                break;
            }
        }

        return ans;
    }


    // Approach 2: ----------------- Optimal Approach ----------------------

    public TreeNode lowestCommonAncestorOptimal(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;

        TreeNode left = lowestCommonAncestorOptimal(root.left, p, q);
        TreeNode right = lowestCommonAncestorOptimal(root.right, p, q);

        if (left != null && right != null) return root;

        if (left != null) return left;

        return right;
    }
}
