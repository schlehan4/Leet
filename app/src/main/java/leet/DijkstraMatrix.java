/*
You are given a m x n matrix grid. Initially, you are located at the top-left corner (0, 0), 
and in each step, you can only move right or down in the matrix.
Among all possible paths starting from the top-left corner (0, 0) 
and ending in the bottom-right corner (m - 1, n - 1), 
find the path with the maximum non-negative product. 
The product of a path is the product of all integers in the grid cells visited along the path. 
Return the maximum non-negative product modulo 109 + 7. If the maximum product is negative, return -1.
*/
package leet;

public class DijkstraMatrix {
    int MOD = 1_000_000_007;

    public int searchMaximumPathPosIntOnly(int[][] matrix) {
        int dist[][] = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (i == 0 && j == 0) {
                    dist[i][j] = matrix[i][j];
                } else if (i == 0) {
                    dist[i][j] = dist[i][j - 1] * matrix[i][j];
                } else if (j == 0) {
                    dist[i][j] = dist[i - 1][j] * matrix[i][j];
                } else {
                    dist[i][j] = Math.max(dist[i][j - 1], dist[i - 1][j]) * matrix[i][j];
                }
            }
        }
        return (dist[matrix.length - 1][matrix[0].length - 1]) % MOD;
    }
}
