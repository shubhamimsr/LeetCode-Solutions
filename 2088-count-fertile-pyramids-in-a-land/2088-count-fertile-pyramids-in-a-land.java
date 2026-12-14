class Solution {
    
    private int countInvertedPyramids(int [][]grid){
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int ans = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {
                
                if (grid[i][j] == 1) {

                    dp[i][j] = Math.min(dp[i - 1][j],
                                        Math.min(dp[i - 1][j - 1], dp[i - 1][j + 1])) + 1;

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }

    public int countPyramids(int[][] grid) {
        int gridCount = countInvertedPyramids(grid);
        Collections.reverse(Arrays.asList(grid));
        gridCount += countInvertedPyramids(grid);
        return gridCount;
    }
}