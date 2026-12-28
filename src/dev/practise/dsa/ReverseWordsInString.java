package dev.practise.dsa;

public class ReverseWordsInString {

    public static void main(String[] args) {
        String str = "Java is             awesome";

        System.out.println("Reverse of this sentence is: " + reverseThisSentence(str));
    }

    private static String reverseThisSentence(final String str) {
        if (null == str || str.trim().isEmpty()) {
            return "";
        }
        StringBuilder revStr = new StringBuilder();

        String [] words = str.split("\\s+");
        for (int end = words.length - 1; end >= 0; end--) {
            revStr.append(words[end]);
            if (end != 0) {
                revStr.append(" ");
            }
        }
        return revStr.toString();
    }
}
