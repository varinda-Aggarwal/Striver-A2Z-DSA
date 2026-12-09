
/*
Problem: Boundary Traversal of Binary Tree
Approach: Three Recursive Traversals

1. Left Boundary: Traverse the left boundary from top to bottom. Exclude leaf nodes to avoid duplicates. If a left child is unavailable, move to the right child.
2. Leaf Nodes: Traverse the entire tree using DFS. Add all leaf nodes from left to right.
3. Right Boundary: Traverse the right boundary from bottom to top. Exclude leaf nodes to avoid duplicates. If a right child is unavailable, move to the left child.
Finally, combine all three traversals in the required order.

Time Complexity: O(N)
Each node is visited at most a constant number of times.

Auxiliary Space: O(H)
Recursion stack, where H is the height of the tree.

Output Space: O(N)
For storing the boundary traversal.
*/
package BinarySearchTrees;
import java.util.ArrayList;
class Solution {

    // Definition of TreeNode
    public static class Node {
        int val;
        Node left;
        Node right;

        Node(int val) {
            this.val = val;
        }
    }

    // Add all leaf nodes from left to right
    public void leafNodes(Node root, ArrayList<Integer> list) {
        if(root == null) return;

        if(root.left == null && root.right == null) {
            list.add(root.val);
            return;
        }

        leafNodes(root.left, list);
        leafNodes(root.right, list);
    }

    // Add left boundary from top to bottom
    public void leftNodes(Node root, ArrayList<Integer> list) {
        if(root == null) return;

        // Exclude leaf nodes
        if(root.left == null && root.right == null) return;

        list.add(root.val);

        if(root.left != null) {
            leftNodes(root.left, list);
        }
        else {
            leftNodes(root.right, list);
        }
    }

    // Add right boundary from bottom to top
    public void rightNodes(Node root, ArrayList<Integer> list) {
        if(root == null) return;

        // Exclude leaf nodes
        if(root.left == null && root.right == null) return;

        if(root.right != null) {
            rightNodes(root.right, list);
        }
        else {
            rightNodes(root.left, list);
        }

        // Add while backtracking
        list.add(root.val);
    }

    public ArrayList<Integer> boundaryTraversal(Node root) {
        ArrayList<Integer> list = new ArrayList<>();

        if(root == null) return list;

        // Add root only if it is not a leaf
        if(root.left != null || root.right != null) {
            list.add(root.val);
        }

        // Step 1: Left boundary
        leftNodes(root.left, list);

        // Step 2: Leaf nodes
        leafNodes(root, list);

        // Step 3: Right boundary
        rightNodes(root.right, list);

        return list;
    }
}
