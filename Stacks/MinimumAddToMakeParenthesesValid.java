
/*
Problem: Minimum Add to Make Parentheses Valid (LeetCode 921)
Description: Given a parentheses string s, return the minimum number of parentheses that must be inserted to make the string valid. A valid parentheses string must have properly matched opening '(' and closing ')' brackets.

Example 1:
Input: s = "())"
Output: 1

Example 2:
Input: s = "((("
Output: 3

Example 3:
Input: s = "()))(("
Output: 4


--------------------------------------------------
Approach 1: Brute Force (Using Stack)
--------------------------------------------------

Explanation:

1. Create a Stack<Character> to store unmatched brackets.
2. Traverse the string character by character.
3. If the current character is '(': - Push it into the stack.
4. If the current character is ')':
   - If the stack is not empty and its top is '(': Pop the opening bracket because a valid pair is formed.
   - Otherwise, push the closing bracket into the stack.
5. After traversal, the stack contains all unmatched brackets.
6. Count the remaining opening and closing brackets.
7. Return their sum as the minimum number of insertions.

Time Complexity: O(n)
Space Complexity: O(n)


--------------------------------------------------
Approach 2: Optimal (Using Two Variables)
--------------------------------------------------

Explanation:

1. Use two integer variables:
   - open: Stores unmatched opening brackets.
   - close: Stores unmatched closing brackets.
2. Traverse the string character by character.
3. If the current character is '(': - Increment open.
4. If the current character is ')':
   - If open > 0: Decrement open because a matching opening bracket exists.
   - Otherwise: Increment close because this closing bracket is unmatched.
5. After traversal, open represents unmatched opening brackets and close represents unmatched closing brackets.

6. Return open + close.

Time Complexity: O(n)
Space Complexity: O(1)

*/
package Stacks;
import java.util.Stack;
public class MinimumAddToMakeParenthesesValid {

    // -------------------------------------- Approach 1: Using Stack ------------------------------------

    public int minAddToMakeValidStack(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // If opening bracket, push into stack
            if (ch == '(') {
                st.push(ch);
            }

            // If closing bracket
            else {
                // Check whether a matching opening bracket exists
                if (!st.isEmpty() && st.peek() == '(') {
                    st.pop();
                }

                // Otherwise, push unmatched closing bracket
                else {
                    st.push(ch);
                }
            }
        }

        int open = 0;
        int close = 0;

        // Count unmatched brackets
        while (!st.isEmpty()) {
            if (st.pop() == '(') {
                open++;
            }
            else {
                close++;
            }
        }
        return open + close;
    }

    // -------------------------------- Approach 2: Optimal: Using Two Variables ------------------------------

    public int minAddToMakeValid(String s) {
        int open = 0;
        int close = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // If opening bracket
            if (ch == '(') {
                open++;
            }

            // If closing bracket and matching opening exists
            else if (ch == ')' && open > 0) {
                open--;
            }

            // If closing bracket has no matching opening
            else {
                close++;
            }
        }
        return open + close;
    }
}
