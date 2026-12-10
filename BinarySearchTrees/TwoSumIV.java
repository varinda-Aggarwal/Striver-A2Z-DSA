/*
Problem: Two Sum IV - Input is a BST (LeetCode 653)

Description:
Given the root of a BST and an integer k, return true if
there exist two different nodes in the BST whose values
add up to k.

Approach: DFS + HashSet

1. Traverse the tree using DFS.
2. For each node, calculate the remaining value:
   remaining = k - root.val.
3. Check whether the remaining value already exists in
   the HashSet.
4. If it exists, return true because we found a pair
   whose sum equals k.
5. Otherwise, add the current node's value to the HashSet.
6. Recursively search the left and right subtrees.
7. If no valid pair is found, return false.

The HashSet helps us find the required complement in
O(1) average time.

Time Complexity: O(N)
Each node is visited at most once, with O(1) average
HashSet operations.

Auxiliary Space: O(N)
For storing node values in the HashSet.

Recursion Stack: O(H)
Where H is the height of the tree.
*/

package BinarySearchTrees;
import java.util.HashSet;
public class TwoSumIV {

    // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public boolean helper(TreeNode root, int k, HashSet<Integer> set) {
        if(root == null) return false;
        int remaining = k - root.val;

        // Check whether the complement already exists
        if(set.contains(remaining)) return true;

        // Store the current node's value
        else set.add(root.val);

        // Search in left and right subtrees
        return helper(root.left, k, set) || helper(root.right, k, set);
    }

    public boolean findTarget(TreeNode root, int k) {
        HashSet<Integer> set = new HashSet<>();
        return helper(root, k, set);
    }
}
