package dev.practise.arrays;

public class PalindromeCheck {

    public static void main(String[] args) {
        String str = "madame";

        System.out.println("Provided string is " + (isPalindrome(str) ? "palindrome" : "not palindrome"));
    }

    private static boolean isPalindrome(final String str) {
        for (int begin = 0, end = str.length() - 1; begin < end; begin++, end--) {
            if (str.charAt(begin) != str.charAt(end)) {
                return false;
            }
        }
        return true;
    }
}
