/*
Problem: Construct Binary Tree from Preorder and Inorder Traversal (LeetCode 105)

Description:
Given two integer arrays preorder and inorder, construct and return the binary tree.

Approach: Optimized (Recursion + HashMap)

Explanation:
1. Preorder traversal gives the root node because the first element is always the root.
2. Store each element of the inorder array along with its index in a HashMap.
3. Find the root's index in the inorder array using the HashMap.
4. Calculate the number of nodes in the left subtree using:
   leftSize = rootIndex - inlow.
5. Recursively construct the left subtree using the corresponding preorder and inorder ranges.
6. Recursively construct the right subtree using the remaining ranges.
7. Return the constructed root node.

Time Complexity: O(N) - Average case
Space Complexity: O(N) - HashMap + Recursion Stack
*/

package BinarySearchTrees;
import java.util.HashMap;
public class ConstructBinaryTreePreorderInorder {

     // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode helper(int[] preorder, int prelow, int prehigh, int inlow, int inhigh, HashMap<Integer, Integer> map) {
        if(prelow > prehigh || inlow > inhigh) return null;    // Base case

        TreeNode root = new TreeNode(preorder[prelow]);      // First element of preorder is the root 

        int i = map.get(root.val);       // Find root index in inorder using HashMap

        int leftSize = i - inlow;        // Number of nodes in the left subtree

        // Construct left and right subtrees
        root.left = helper(preorder, prelow + 1, prelow + leftSize, inlow, i - 1, map);
        root.right = helper(preorder, prelow + leftSize + 1, prehigh, i + 1, inhigh, map);
        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Store inorder values with their indices
        for(int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        int n = preorder.length;
        return helper(preorder, 0, n - 1, 0, n - 1, map);
    }
}
