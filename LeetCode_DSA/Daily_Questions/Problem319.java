//Daily Question : 24/12/26
//319. Bulb Switcher
//Approach:1.  The problem can be solved by finding factors of each round and toggling the bulbs accordingly 
//         2.  If the number of factors is odd then the bulb will be on else it will be off
//         3.  The bulbs that are perfect squares will be the ones that are on after n rounds because they have an odd number of factors
//         4.  The problem can be solved by finding the number of perfect squares less than or equal to n 
//         5.  The bulbs that are perfect squares will be the ones that are on after n rounds
//         6.  The number of perfect squares less than or equal to n can be found by taking the square root of n and flooring it
//         7.  Time Complexity: O(1) as we are performing constant time operations
//         8.  Space Complexity: O(1) as we are not using any extra space

package Daily_Questions;
import java.util.Scanner;

class Solution319 {
    public int bulbSwitch(int n) {
        int res =(int) Math.floor(Math.sqrt(n));
        return res;
    }
}

public class  Problem319 {
    public static void main(String[] args) {
        Solution319 solution = new Solution319();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rounds (n): ");
        int n = sc.nextInt();
        int result = solution.bulbSwitch(n);
        System.out.println("Number of bulbs that are on after " + n + " rounds: " + result);
        sc.close();
    }
}