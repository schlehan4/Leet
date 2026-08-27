package leet;

import java.util.HashMap;

public class OutOfBoundPath {
    final long MOD = 1_000_000_007L;
    HashMap<State, Long> paths = new HashMap<>();

    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        long numPaths = 0;
        for (int i = 1; i <= maxMove; i++) {
            numPaths = (numPaths + countPaths(m, n, startRow, startColumn, i)) % MOD;
        }
        return (int) (numPaths % MOD);
    }

    private long countPaths(int m, int n, int row, int col, long movesLeft) {

        State currState = new State(row, col, movesLeft);
        if (paths.containsKey(currState)) {
            return paths.get(currState);
        }
        long path = 0;
        if (movesLeft == 1) {
            path = movesOutOfBounds(m, n, row, col);
        } else {
            if (row > 0) {
                path = (path + countPaths(m, n, row - 1, col, movesLeft - 1)) % MOD;
            }
            if (row < m - 1) {
                path = (path + countPaths(m, n, row + 1, col, movesLeft - 1)) % MOD;
            }
            if (col > 0) {
                path = (path + countPaths(m, n, row, col - 1, movesLeft - 1)) % MOD;
            }
            if (col < n - 1) {
                path = (path + countPaths(m, n, row, col + 1, movesLeft - 1)) % MOD;
            }
        }
        paths.put(currState, path);
        return path;
    }

    private int movesOutOfBounds(int m, int n, int row, int col) {
        int path = 0;
        if (row == 0) {
            path += 1;
        }
        if (row == m - 1) {
            path += 1;
        }
        if (col == 0) {
            path += 1;
        }
        if (col == n - 1) {
            path += 1;
        }
        return path;
    }

    private record State(int row, int column, long movesLeft) {
    }
}
