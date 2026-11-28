
/*
Problem: Basic Calculator II (LeetCode 227)

Description: Given a string s which contains non-negative integers and operators (+, -, *, /), evaluate the expression and return its result.
The expression contains spaces and follows standard operator precedence. Multiplication and division have higher precedence than addition and subtraction.
Division should truncate toward zero.

Example 1:
Input: s = "3+2*2"
Output: 7

Example 2:
Input: s = " 3/2 "
Output: 1

Example 3:
Input: s = " 3+5 / 2 "
Output: 5


Approach: Stack (Optimal)

Explanation:
1. Create a stack to store integer values.
2. Maintain a sign variable to track the previous operator.
3. Use a num variable to construct multi-digit numbers.
4. Traverse the string character by character.
5. If the current character is a digit:
   - Build the complete number using num = num * 10 + digit.
6. When an operator or the last character is encountered:
   - If sign is '+', push num into the stack.
   - If sign is '-', push -num into the stack.
   - If sign is '*', pop the previous number, multiply it by num and push the result.
   - If sign is '/', pop the previous number, divide it by num and push the result.
7. Update sign with the current operator and reset num to 0.
8. Finally, calculate the sum of all elements in the stack. This gives the final answer.

Time Complexity: O(n)
The string is traversed once and the stack is traversed once.

Space Complexity: O(n)
In the worst case, the stack stores all numbers.

--------------------------------------------------
*/

package Stacks;
import java.util.Stack;
public class BasicCalculatorII {
    public int calculate(String s) {
        Stack<Integer> st = new Stack<>();
        char sign = '+';
        int num = 0;
        for(int i = 0; i < s.length(); i++) {

            // Build the complete number
            if(Character.isDigit(s.charAt(i))) {
                num = num * 10 + s.charAt(i) - '0';
            }

            // Process number when operator or last character is found
            if((!Character.isDigit(s.charAt(i)) && s.charAt(i) != ' ') || i == s.length() - 1) {
                if(sign == '+') {
                    st.push(num);
                }
                else if(sign == '-') {
                    st.push(-num);
                }
                else if(sign == '*') {
                    st.push(st.pop() * num);
                }
                else {
                    st.push(st.pop() / num);
                }

                sign = s.charAt(i);
                num = 0;
            }
        }

        // Calculate final result
        int res = 0;
        for(int val : st) {
            res += val;
        }
        return res;
    }
}
