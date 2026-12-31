//70. Climbing Stairs
//Approach: Dynamic Programming
//         1.  Create an array dp of size n+1 to store the number of distinct ways to reach each step
//         2.  Initialize dp[0] and dp[1] to 1, as there is only one way to reach the first step (by taking one step) and one way to reach the ground (by doing nothing)
//         3.  Iterate from 2 to n, and for each step i, calculate the number of distinct ways to reach that step by summing the number of ways to reach the previous two steps (dp[i] = dp[i-1] + dp[i-2])
//         4.  Return dp[n] as the final result, which represents the number of distinct ways to reach the top of the staircase 
//         5.  Time Complexity: O(n) as we are iterating through the steps once
//         6.  Space Complexity: O(n) as we are using an array of size n+1 to store the number of distinct ways to reach each step




package DP;
import java.util.Scanner;

class Solution {
    public int climbStairs(int n) {
        int[] dp = new int[n + 1];

        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }
}

public class Problem70 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of stairs: ");
        int n = sc.nextInt();
        int ways = solution.climbStairs(n);
        System.out.println("Number of distinct ways to climb to the top: " + ways);
        sc.close();
    }
}
