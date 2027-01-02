/*
Problem: Top View of Binary Tree (GFG)

Given a binary tree, return the top view of the tree. The top view contains the nodes visible when the tree is viewed from the top.

Approach: BFS + Queue + TreeMap

Explanation:
1. Use BFS to traverse the tree level by level.
2. Store each node along with its horizontal distance (HD) in a Pair.
3. Root has HD = 0.
4. Left child has HD = parent HD - 1.
5. Right child has HD = parent HD + 1.
6. Store the first node encountered at each HD in the TreeMap.
7. TreeMap automatically sorts keys in ascending order.
8. Add the map values to the result list to get the top view.

Time Complexity: O(N log N)
Space Complexity: O(N)
*/
package BinarySearchTrees;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeMap;

public class TopViewOfBinaryTree {
    public static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.data = val;
        }
    }

    class Pair {
        TreeNode node;
        int hd;

        Pair(TreeNode node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public ArrayList<Integer> topView(TreeNode root) {

        // BFS + Queue + TreeMap
        Queue<Pair> q = new LinkedList<>();
        ArrayList<Integer> list = new ArrayList<>();

        if (root == null) return list;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        q.add(new Pair(root, 0));

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                Pair temp = q.poll();

                TreeNode curr = temp.node;
                int hd = temp.hd;

                // Store the first node at each horizontal distance
                if (!map.containsKey(hd)) {
                    map.put(hd, curr.data);
                }

                // Add left and right children
                if (curr.left != null) {
                    q.add(new Pair(curr.left, hd - 1));
                }

                if (curr.right != null) {
                    q.add(new Pair(curr.right, hd + 1));
                }
            }
        }

        // Add values in sorted HD order
        for (int value : map.values()) {
            list.add(value);
        }

        return list;
    }
}
