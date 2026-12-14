class Solution {

    public int countPyramids(int[][] grid) {
        int ans = count(grid);

        int m = grid.length;
        int n = grid[0].length;

        int[][] reverse = new int[m][n];

        for (int i = 0; i < m; i++) {
            reverse[i] = grid[m - 1 - i].clone();
        }

        ans += count(reverse);

        return ans;
    }

    private int count(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int ans = 0;

        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }

        for (int i = m - 2; i >= 0; i--) {

            for (int j = 1; j < n - 1; j++) {

                if (dp[i][j] == 1) {

                    dp[i][j] = Math.min(
                        dp[i + 1][j - 1],
                        Math.min(dp[i + 1][j], dp[i + 1][j + 1])
                    ) + 1;

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }
}