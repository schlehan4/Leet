/*
You are given a 0-indexed binary string s and two integers minJump and maxJump. In the beginning, you are standing at index 0, which is equal to '0'. You can move from index i to index j if the following conditions are fulfilled:

    i + minJump <= j <= min(i + maxJump, s.length - 1), and
    s[j] == '0'.

Return true if you can reach index s.length - 1 in s, or false otherwise.
To make it so we only have to go over the array once we set a sliding window, and keep track of the reachable states: start at i=0 -> is reachable i=1 is reachable, if canReach[i-maxJump] ... canReach[i-minJump] exists and so on.
*/
package leet;

public class JumpGame2nd {
    public boolean canReach(String s, int minJump, int maxJump) {
        boolean[] reachable = new boolean[s.length()];
        reachable[0] = true;
        int reachableIinWindow = 0;

        for (int i = 1; i < s.length(); i++) {
            // check if the nextIndex is reachable
            int nextIndex = i - minJump;
            if (nextIndex >= 0 && reachable[nextIndex]) {
                reachableIinWindow++;
            }
            // check if the index that left the window was reachable
            int remove = i - maxJump - 1;
            if (remove >= 0 && reachable[remove]) {
                reachableIinWindow--;
            }

            if (s.charAt(i) == '0' && reachableIinWindow > 0) {
                reachable[i] = true;
            }
        }
        return reachable[s.length() - 1];
    }

}
