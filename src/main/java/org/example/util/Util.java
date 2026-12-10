package org.example.util;

public class Util {
    /**
     * Converts each word in a string to title case, e.g. "computer SCIENCE" -> "Computer Science"
     * @param str the string to be converted, words are separated by spaces
     * @return the string in title case
     */
    public static String toTitleCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        String[] words = str.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            if (!word.isEmpty()) {
                word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }

            result += word;

            if (i < words.length - 1) {
                result += " ";
            }
        }

        return result;
    }
}
