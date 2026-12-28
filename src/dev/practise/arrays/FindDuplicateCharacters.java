package dev.practise.arrays;

import java.util.HashMap;
import java.util.Map;

public class FindDuplicateCharacters {

    public static void main(String[] args) {
        String str = "mississippi";

        System.out.println("Duplicate characters are: " + findDuplicateCharacters(str));
    }

    private static Map<Character, Integer> findDuplicateCharacters(final String str) {
        Map<Character, Integer> charCountMap = new HashMap<>();
        char[] chArray = str.toCharArray();
        for(char ch: chArray) {
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
        }
        System.out.println(charCountMap);
        charCountMap.entrySet().removeIf(e -> e.getValue() <= 1);

        return charCountMap;
    }
}
