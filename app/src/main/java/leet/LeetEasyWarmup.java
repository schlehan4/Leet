package leet;

public class LeetEasyWarmup {
    public boolean divisorGame(int n) {
        return (n % 2) == 0 ? true : false;
    }

    public int tribonacci(int n) {
        int[] trib = new int[Math.max(n + 1, 3)];
        trib[0] = 0;
        trib[1] = 1;
        trib[2] = 1;
        for (int i = 3; i <= n; i++) {
            trib[i] = trib[i - 1] + trib[i - 2] + trib[i - 3];
        }
        return trib[n];
    }
}
