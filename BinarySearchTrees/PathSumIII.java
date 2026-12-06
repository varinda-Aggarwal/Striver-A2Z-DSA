/*
Problem: Path Sum III (LeetCode 437)
Description: Given the root of a binary tree and an integer targetSum, return the number of paths where the sum of the node values in the path equals targetSum.
The path must go downwards (from parent to child), but it does not need to start or end at the root or a leaf.

--------------------------------------------------

Approach 1: Brute Force (DFS)

Explanation:
1. Use pathSum() to consider every node as a starting point.
2. Use path() to calculate all downward path sums starting from that particular node.
3. Whenever the running sum equals targetSum, increment count.
4. Recursively explore the left and right subtrees.
5. Add the results from both functions to get the total count.

Time Complexity: O(N^2) in the worst case.
Space Complexity: O(H) for the recursion stack.

--------------------------------------------------

Approach 2: Optimal (Prefix Sum + HashMap)

Explanation:
1. Maintain a running prefix sum from the root to the current node.
2. Calculate remaining = sum - targetSum.
3. Check the HashMap for the frequency of this remaining sum. This frequency represents the number of valid paths ending at the current node.
4. Store the current prefix sum in the HashMap and increase its frequency.
5. Recursively explore the left and right subtrees.
6. Backtrack by removing the current prefix sum from the map after both recursive calls.
7. Initialize the map with (0, 1) to handle paths starting from the root.

Time Complexity: O(N).
Space Complexity: O(N) including the HashMap and recursion stack.
*/

package BinarySearchTrees;
import java.util.HashMap;
public class PathSumIII {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    // Approach 1: Brute Force (DFS)

    public int path(TreeNode root, int targetSum, long sum, int count) {
        if(root == null) return 0;
        sum += root.val;
        if(sum == targetSum) count++;
        return count + path(root.left, targetSum, sum, 0) + path(root.right, targetSum, sum, 0);
    }

    public int pathSumBruteForce(TreeNode root, int targetSum) {
        if(root == null) return 0;

        // Count all paths starting from the current node
        int count = path(root, targetSum, 0, 0);

        // Consider left and right children as starting nodes
        count += pathSumBruteForce(root.left, targetSum);
        count += pathSumBruteForce(root.right, targetSum);

        return count;
    }


    // Approach 2: Optimal (Prefix Sum + HashMap)

    public int prefixPath(TreeNode root, int targetSum, long sum, int count, HashMap<Long, Integer> map) {
        if(root == null) return 0;

        sum += root.val;                            // Update the running prefix sum

        long remaining = sum - targetSum;           // Find the required previous prefix sum

        count += map.getOrDefault(remaining, 0);    // Count all valid paths ending at the current node

        map.put(sum, map.getOrDefault(sum, 0) + 1); // Store the current prefix sum and its frequency

        // Explore left and right subtrees
        int left = prefixPath(root.left, targetSum, sum, 0, map);
        int right = prefixPath(root.right, targetSum, sum, 0, map);

        // Backtracking: remove the current prefix sum
        int freq = map.get(sum);
        if(freq == 1) map.remove(sum);
        else map.put(sum, freq - 1);

        return count + left + right;
    }

    public int pathSum(TreeNode root, int targetSum) {
        HashMap<Long, Integer> map = new HashMap<>();

        map.put(0L, 1);               // Initialize with an empty prefix sum

        return prefixPath(root, targetSum, 0L, 0, map);
    }
}
