 /*
Problem: Find the bottom view of a binary tree.

Approach:
    1. Use BFS traversal with a Queue.
    2. Maintain horizontal distance (HD) for every node.
    3. Store node value against its HD in a HashMap.
    4. Overwrite the value whenever another node has the same HD.
    5. Track minimum and maximum HD to maintain left-to-right order.
    6. Traverse from min HD to max HD and add values to the result.
    
Time Complexity: O(N) expected
Space Complexity: O(N)
*/

package BinarySearchTrees;
import java.util.*;
public class BottomViewOfBinaryTree {

     public static class Node {
        int data;
        Node left;
        Node right;

        Node(int val) {
            this.data = val;
        }
    }

    class Pair {
        Node node;
        int hd;

        Pair(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public ArrayList<Integer> bottomView(Node root) {
        ArrayList<Integer> list = new ArrayList<>();
        if(root == null) return list;
        Queue<Pair> q = new LinkedList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        int min = 0;
        int max = 0;

        q.add(new Pair(root, 0));

        while(!q.isEmpty()) {
            Pair temp = q.poll();
            Node curr = temp.node;
            int hd = temp.hd;

            // Overwrite to keep the bottom-most node
            map.put(hd, curr.data);

            min = Math.min(min, hd);
            max = Math.max(max, hd);

            if(curr.left != null) {
                q.add(new Pair(curr.left, hd - 1));
            }

            if(curr.right != null) {
                q.add(new Pair(curr.right, hd + 1));
            }
        }

        // Collect values from leftmost HD to rightmost HD
        for(int i = min; i <= max; i++) {
            list.add(map.get(i));
        }
        return list;
    }
}