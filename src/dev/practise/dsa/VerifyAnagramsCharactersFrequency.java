package dev.practise.dsa;

import java.util.HashMap;
import java.util.Map;

public class VerifyAnagramsCharactersFrequency {

    public static void main(String[] args) {
        String str1 = "aabb";
        String str2 = "abab";

        System.out.println("The two strings " + (areAnagrams(str1, str2) ? "are" : "are not") + " anagrams");
    }

    private static boolean areAnagrams(final String str1, final String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        Map<Character, Integer> str1CharCount = new HashMap<>();

        for (Character ch : str1.toCharArray()) {
            str1CharCount.put(ch, str1CharCount.getOrDefault(ch, 0) + 1);
        }
        for (Character ch: str2.toCharArray()) {
            Integer charFreq = str1CharCount.get(ch);
            if (null == charFreq || charFreq-- <= 0) {
                return false;
            }
            str1CharCount.put(ch, charFreq);
        }
        return true;
    }
}
