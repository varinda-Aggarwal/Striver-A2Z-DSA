/*
Problem: Construct Binary Tree from Inorder and Postorder Traversal (LeetCode 106)

Description:
Given two integer arrays inorder and postorder, construct and return the binary tree.

Approach: Optimized (Recursion + HashMap)

Explanation:
1. Postorder traversal follows Left -> Right -> Root, so the last element is the root node.
2. Store each element of the inorder array along with its index in a HashMap.
3. Find the root's index in the inorder array using the HashMap.
4. Calculate the number of nodes in the left subtree:
   leftSize = rootIndex - inlow.
5. Recursively construct the left subtree using the corresponding inorder and postorder ranges.
6. Recursively construct the right subtree using the remaining ranges, excluding the root.
7. Return the constructed root node.

Time Complexity: O(N) - Average case
Space Complexity: O(N) - HashMap + Recursion Stack
*/

package BinarySearchTrees;
import java.util.HashMap;
class ConstructBinaryTreeInorderPostorder {

    // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }


    public TreeNode helper(int[] inorder, int inlow, int inhigh, int[] postorder, int postlow, int posthigh, HashMap<Integer, Integer> map) {
        if(inlow > inhigh || postlow > posthigh) return null;     // Base case
         
        TreeNode root = new TreeNode(postorder[posthigh]);       // Last element of postorder is the root

        int i = map.get(root.val);                             // Find root index in inorder using HashMap
     
        int size = i - inlow;                               // Number of nodes in the left subtree

        // Construct left subtree
        root.left = helper(inorder, inlow, i - 1, postorder, postlow, postlow + size - 1, map);

        // Construct right subtree
        root.right = helper(inorder, i + 1, inhigh, postorder, postlow + size, posthigh - 1, map);

        return root;
    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store inorder values with their indices
        for(int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        int n = inorder.length;
        return helper(inorder, 0, n - 1, postorder, 0, n - 1, map);
    }
}
