package dev.practise.arrays;

import java.util.HashMap;
import java.util.Map;

public class FindTheFirstNonRepeatingCharacter {

    public static void main(String[] args) {
        String str = "programming";

        System.out.println("First non repeating character is: " + findFirstNonRepeatingCharacter(str));
    }

    private static char findFirstNonRepeatingCharacter(final String str) {
        Map<Character, Integer> charCountMap = new HashMap<>();
        char[] chArray = str.toCharArray();
        for(char ch: chArray) {
            if (charCountMap.containsKey(ch)) {
                charCountMap.put(ch, charCountMap.get(ch) + 1);
            } else {
                charCountMap.put(ch, 1);
            }
        }
        System.out.println(charCountMap);
        for(char ch: chArray) {
            if(charCountMap.get(ch) == 1) {
                return ch;
            }
        }

        return ' ';
    }
}
