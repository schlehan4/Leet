package leet;

public class BinaryGap {
    public int binaryGap(int n) {
        int maxDist = 0;
        int lastPosish = -1;
        int currentPosish = 0;
        while (n > 0) {
            if ((n & 1) == 1) {
                if (lastPosish != -1) {
                    int dist = currentPosish - lastPosish;
                    maxDist = maxDist > dist ? maxDist : dist;
                }
                lastPosish = currentPosish;
            }
            currentPosish++;
            n = n >> 1;
        }
        return maxDist;
    }

}
