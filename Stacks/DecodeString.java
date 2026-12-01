
/*
Problem: Decode String (LeetCode 394)

Description: Given an encoded string, return its decoded string. The encoding rule is: k[encoded_string], where the encoded_string inside the square brackets is repeated exactly k times.
Nested encodings are also supported.

Example:
Input: s = "3[a2[c]]"
Output: "accaccacc"

Input: s = "2[abc]3[cd]ef"
Output: "abcabccdcdcdef"

--------------------------------------------------
Approach 1: Brute Force (Repeated String Replacement)
--------------------------------------------------

Explanation:
1. Use a StringBuilder to store the input string.
2. Repeatedly traverse the string to find the innermost opening and closing brackets.
3. Extract the number before the opening bracket.
4. Extract the substring present between the brackets.
5. Repeat this substring k times using another StringBuilder.
6. Replace the complete encoded portion, including the number and brackets, with the decoded substring.
7. Repeat the process until no encoded brackets remain.
8. Return the final decoded string.

Time Complexity: O(n + L^2) upper bound for this implementation, where n is the encoded input length and L is the decoded length.
Space Complexity: O(L)

--------------------------------------------------
Approach 2: Optimal (Using Two Stacks)
--------------------------------------------------

Explanation:
1. Create two stacks:
   - Stack<Integer> num: Stores repetition counts.
   - Stack<StringBuilder> st: Stores previous strings.
2. Use a StringBuilder curr to build the current decoded string.
3. Traverse the input string character by character.
4. If the character is a digit: Build the complete number using val = val * 10 + digit
5. If the character is '[':
   - Push val into the number stack.
   - Push curr into the string stack.
   - Reset curr to an empty StringBuilder.
   - Reset val to 0.
6. If the character is ']':
   - Pop the repetition count k from the number stack.
   - Pop the previous string from the string stack.
   - Repeat the current string k times.
   - Append the repeated string to the previous string.
   - Update curr with the combined string.
7. If the character is an alphabet:
   - Append it to curr.
8. Return curr as a string.

Time Complexity: O(n + L), where n is the encoded input length and L is the decoded output length.
Space Complexity: O(n + L), including stacks and decoded output.

*/
package Stacks;
import java.util.Stack;
public class DecodeString {

    // --------------------------- Approach 1: Brute Force: Repeated String Replacement --------------------------

    public String decodeStringBrute(String s) {
        boolean isEncoded = false;
        StringBuilder sb = new StringBuilder(s);

        while (!isEncoded) {
            isEncoded = true;
            int opening = -1;
            int numStart = -1;
            int num = 0;

            for (int i = 0; i < sb.length(); i++) {

                // Extract repetition number
                if (Character.isDigit(sb.charAt(i))) {
                    if (i == 0 || !Character.isDigit(sb.charAt(i - 1))) {
                        num = 0;
                        numStart = i;
                    }
                    num = num * 10 + (sb.charAt(i) - '0');
                }

                // Find opening bracket
                else if (sb.charAt(i) == '[') {
                    opening = i;
                }

                // Find closing bracket
                else if (sb.charAt(i) == ']') {

                    // Extract substring inside brackets
                    String sub = sb.substring(opening + 1, i);

                    // Repeat substring k times
                    StringBuilder repeated = new StringBuilder();

                    for (int j = 0; j < num; j++) {
                        repeated.append(sub);
                    }

                    // Replace encoded portion with decoded string
                    sb.replace(numStart, i + 1, repeated.toString());
                    isEncoded = false;
                    break;
                }
            }
        }
        return sb.toString();
    }

    // ------------------------------ Approach 2: Optimal : Using Two Stacks ----------------------------------

    public String decodeStringOptimal(String s) {

        // Stack to store repetition numbers
        Stack<Integer> num = new Stack<>();

        // Stack to store previously traversed strings
        Stack<StringBuilder> st = new Stack<>();

        // Current decoded string
        StringBuilder curr = new StringBuilder();

        int val = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // If character is a digit
            if (Character.isDigit(ch)) {
                val = val * 10 + (ch - '0');
            }

            // If opening bracket is encountered
            else if (ch == '[') {
                num.push(val);                    // Store repetition count
                st.push(curr);                    // Store previous string
                curr = new StringBuilder();       // Reset current string and number
                val = 0;
            }

            // If closing bracket is encountered
            else if (ch == ']') {

                // Pop previous string and repetition count
                StringBuilder sb = st.pop();
                int k = num.pop();

                // Repeat current string k times
                StringBuilder repeated = new StringBuilder();

                for (int j = 0; j < k; j++) {
                    repeated.append(curr);
                }

                // Merge with previous string
                sb.append(repeated);
                curr = sb;
            }

            // If character is an alphabet
            else {
                curr.append(ch);
            }
        }
        return curr.toString();
    }
}
