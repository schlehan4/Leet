package leet;

public class BackspaceStringCom {
    /*
     * Given two strings s and t, return true if they are equal when both are typed
     * into empty text editors. '#' means a backspace character.
     * 
     * Note that after backspacing an empty text, the text will continue empty.
     */
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;

        while (i >= 0 || j >= 0) {

            // move i to the next valid character in s
            i = getNextValidIndex(s, i);

            // move j to the next valid character in t
            j = getNextValidIndex(t, j);

            // compare the characters (handle one pointer reaching -1)
            if (i < 0 ^ j < 0) {
                return false;
            } else if ((i >= 0 && j >= 0) && s.charAt(i) != t.charAt(j)) {
                return false;
            }

            // move both pointers left
            i--;
            j--;
        }

        return true;
    }

    private int getNextValidIndex(String str, int index) {
        int backspaces = 0;

        while (index >= 0) {
            if (str.charAt(index) == '#') {
                backspaces++;
                index--;
            } else if (backspaces > 0) {
                backspaces--;
                index--;
            } else {
                return index;
            }
        }
        return index;
    }
}
