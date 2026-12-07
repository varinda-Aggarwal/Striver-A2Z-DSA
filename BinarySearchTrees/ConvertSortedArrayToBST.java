
/*
Problem: Convert Sorted Array to Binary Search Tree (LeetCode 108)
Description: Given an integer array nums where elements are sorted in ascending order, convert it into a height-balanced Binary Search Tree.

Approach: Recursion + Divide and Conquer

Explanation:
1. Find the middle element of the array using: mid = low + (high - low) / 2.
2. Create a TreeNode using nums[mid]. This becomes the root of the current subtree.
3. Recursively construct the left subtree using the left half of the array.
4. Recursively construct the right subtree using the right half of the array.
5. If low > high, return null because no elements are left to process.
6. Return the constructed root node.

Time Complexity: O(N)
Space Complexity: O(log N) - Recursion Stack
*/
package BinarySearchTrees;
class ConvertSortedArrayToBST {

     // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode helper(int[] nums, int low, int high) {
        if(low > high) return null;       // Base case

        int mid = low + (high - low) / 2;       // Find middle element

        TreeNode root = new TreeNode(nums[mid]);    // Create root node

        // Construct left and right subtrees
        root.left = helper(nums, low, mid - 1);
        root.right = helper(nums, mid + 1, high);
        return root;
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        return helper(nums, low, high);
    }
}
