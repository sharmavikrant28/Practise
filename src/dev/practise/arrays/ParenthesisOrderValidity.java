package dev.practise.arrays;

import java.util.*;

public class ParenthesisOrderValidity {

    public static List<Character> OPENING_PARENTHESIS = List.of('[', '(', '{');
    public static List<Character> CLOSING_PARENTHESIS = List.of(']', ')', '}');
    public static Map<Character, Character> openingClosingCharMap = new HashMap<>();
    static {
        openingClosingCharMap.put(']', '[');
        openingClosingCharMap.put(')', '(');
        openingClosingCharMap.put('}', '{');
    }

    public static void main(String[] args) {
        String input = "([)]";
                //"(((";
                // "()[]{}";
                //"((((()))";
        System.out.println("Parenthesis order is valid?: "+ isValidParenthesisOrder(input));
    }

    private static boolean isValidParenthesisOrder(final String input) {

        if (input.isEmpty()) {
            return true;
        }
        if (input.length()%2 != 0) {
            return false;
        }
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch: input.toCharArray()) {
            if (OPENING_PARENTHESIS.contains(ch)) {
                stack.push(ch);
            } else if (!stack.isEmpty() && CLOSING_PARENTHESIS.contains(ch)){
                char elementInStack = stack.pop();
                if (elementInStack != openingClosingCharMap.get(ch)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }
}
