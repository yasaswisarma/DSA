//cspell: ignore nums
//198. House Robber
//Approach: Dynamic Programming
//         1.  Create an array dp of size n to store the maximum amount of money that can be robbed up to each house
//         2.  Initialize dp[0] to nums[0] and dp[1] to the maximum of nums[0] and nums[1], as the robber can either rob the first house or the second house, but not both
//         3.  Iterate from 2 to n-1, and for each house i, calculate the maximum amount of money that can be robbed by either robbing the current house and adding it to the maximum amount robbed up to house i-2 (dp[i] = max(nums[i] + dp[i-2], dp[i-1])), or skipping the current house and taking the maximum amount robbed up to house i-1
//         4.  Return dp[n-1] as the final result, which represents the maximum amount of money that can be robbed from all houses
//         5.  Time Complexity: O(n) as we are iterating through the houses once
//         6.  Space Complexity: O(n) as we are using an array of size n to store the maximum amount of money that can be robbed up to each house




package DP;
import java.util.Scanner;

class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];

        if (n == 1) {
            return nums[0];
        }

        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(nums[i] + dp[i-2], dp[i-1]);
        }

        return dp[n-1];
    }
}

public class Problem198 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of houses: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter the amount of money in each house:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int maxAmount = solution.rob(nums);
        System.out.println("Maximum amount of money that can be robbed: " + maxAmount);
        sc.close();
    }
}
