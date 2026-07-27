package leet;

import java.util.ArrayList;

public class FlippingGame {
    int[] fronts;
    int[] backs;

    public FlippingGame() {
    }

    public int findSmallestGoodNumber(int[] fronts, int[] backs) {
        int goodNumber = 1001;

        ArrayList<Integer> forbiddenNumers = new ArrayList<>();
        for (int i = 0; i < fronts.length; i++) {
            if (fronts[i] == backs[i]) {
                forbiddenNumers.add(fronts[i]);
            }
        }
        for (int i = 0; i < fronts.length; i++) {
            if (!(forbiddenNumers.contains(fronts[i])) & fronts[i] < goodNumber) {
                goodNumber = fronts[i];
            }
            if (!(forbiddenNumers.contains(backs[i])) & backs[i] < goodNumber) {
                goodNumber = backs[i];
            }
        }

        if (goodNumber == 1001) {
            return 0;
        }
        return goodNumber;
    }

}
