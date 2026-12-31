//62. Unique Paths
//Approach: Dynamic Programming
//         1.  Create a 2D array dp of size m x n to store the number of unique paths to each cell
//         2.  Initialize the first row and first column of dp to 1, as there is only one way to reach any cell in the first row or first column (by moving right or down respectively)
//         3.  Iterate through the dp array starting from cell (1,1), and for each cell (i,j), calculate the number of unique paths to that cell by summing the number of unique paths to the cell above it (dp[i-1][j]) and the cell to the left of it (dp[i][j-1])
//         4.  Return dp[m-1][n-1] as the final result, which represents the number of unique paths from the top-left corner to the bottom-right corner of the grid
//         5.  Time Complexity: O(m*n) as we are iterating through the dp array once
//         6.  Space Complexity: O(m*n) as we are using a 2D array of size m x n to store the number of unique paths to each cell




package DP;
import java.util.Scanner;

class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }

        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }

        return dp[m - 1][n - 1];
    }
}

public class Problem62 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows (m): ");
        int m = sc.nextInt();
        System.out.print("Enter the number of columns (n): ");
        int n = sc.nextInt();
        int uniquePaths = solution.uniquePaths(m, n);
        System.out.println("Number of unique paths from top-left to bottom-right: " + uniquePaths);
        sc.close();
    }
}
