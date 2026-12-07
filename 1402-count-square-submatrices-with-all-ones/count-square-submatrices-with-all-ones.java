
class Solution {
    public int countSquares(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int count = 0;

        int[] prev = new int[m];
        int[] temp = new int[m];

        // First row
        for (int j = 0; j < m; j++) {
            prev[j] = matrix[0][j];
            count += prev[j];
        }

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (j == 0) {
                    temp[j] = matrix[i][j];
                } else {
                    if (matrix[i][j] == 1) {
                        temp[j] = Math.min(
                            prev[j],
                            Math.min(prev[j - 1], temp[j - 1])
                        ) + 1;
                    } else {
                        temp[j] = 0;
                    }
                }
                count += temp[j];
            }
            // Swap arrays
            int[] swap = prev;
            prev = temp;
            temp = swap;
        }
        return count;
    }
}
