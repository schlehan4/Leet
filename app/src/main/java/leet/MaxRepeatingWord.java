package leet;

public class MaxRepeatingWord {
    public int maxRepeating(String sequence, String word) {
        int i = 0;
        int counter = 0;
        while (i < sequence.length()) {
            if (sequence.charAt(i) == word.charAt(0)) {
                int j = 1;
                while (sequence.charAt(i + j) == word.charAt(j) && j < word.length()) {
                    j++;
                }
                if (j == word.length()) {
                    counter++;
                    i += j - 1;
                }
                i += j;
            } else {
                i += 1;
            }
        }
        return counter;
    }
}
