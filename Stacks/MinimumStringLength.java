
/*
Problem: Minimum String Length After Removing Substrings (LeetCode 2696)
Description: Given a string s consisting of uppercase English letters.
In one operation, we can:
1. Select a substring "AB" and remove it.
2. Select a substring "CD" and remove it.
Return the minimum possible length of the string after performing the operations any number of times.

Example 1:
Input: s = "ABFCACDB"
Output: 2

Explanation:
Remove "AB" -> "FCACDB"
Remove "CD" -> "FCAB"
Remove "AB" -> "FC"

Example 2:
Input: s = "ACBBD"
Output: 5


Approach: Stack

Explanation:
1. Create a Stack<Character> to store characters.
2. Traverse the string character by character.
3. If the stack is empty, push the current character.
4. Otherwise, check whether the top of the stack and current character form either "AB" or "CD".
5. If a valid pair is found, pop the top character.
6. Otherwise, push the current character into the stack.
7. Finally, return the stack size.
The stack automatically helps us check adjacent characters after previous substrings have been removed.


Time Complexity: O(n) Each character is pushed and popped at most once.
Space Complexity: O(n) In the worst case, all characters can be stored in the stack.

--------------------------------------------------
*/

package Stacks;
import java.util.Stack;
public class MinimumStringLength {
    public int minLength(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            // If stack is empty, push current character
            if(st.isEmpty()) {
                st.push(s.charAt(i));
            }
            else {
                // Check for removable substrings AB and CD
                if((st.peek() == 'A' && s.charAt(i) == 'B') || (st.peek() == 'C' && s.charAt(i) == 'D')) {
                    st.pop();
                }
                else {
                    st.push(s.charAt(i));
                }
            }
        }
        return st.size();
    }
}
