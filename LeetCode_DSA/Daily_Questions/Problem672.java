//Daily Question : 25/12/26
//672. Bulb Switcher II
//Approach:1.  We can use a mathematical approach to solve this problem. The number of different possible states of the bulbs can be determined by the number of presses and the number of bulbs.
//         2.  If presses is 0, then there is only 1 possible state (all bulbs are off).
//         3.  If n is 1, then there are 2 possible states (on or off).
//         4.  If n is 2, then there are 3 possible states (both on, both off, one on and one off).
//         5.  If presses is 1, then there are 4 possible states (all on, all off, one on and one off, one off and one on).
//         6.  If presses is 2, then there are 7 possible states (all on, all off, one on and one off, one off and one on, two on and two off, two off and two on, one on and two off).
//         7.  If presses is greater than 2, then there are 8 possible states (all on, all off, one on and one off, one off and one on, two on and two off, two off and two on, one on and two off, two on and one off).
//         8.  Time Complexity: O(1) as we are performing constant time operations
//         9.  Space Complexity: O(1) as we are not using any


package Daily_Questions;
import java.util.Scanner;

class Solution672 {
    public int flipLights(int n, int presses) {
        if (presses == 0) {
            return 1;
        }
        if (n == 1) {
            return 2;
        }
        if (n == 2) {
            if(presses==1){
                return 3;
            }
            else{
                return 4;
            }
        }
        if (presses == 1) {
            return 4;
        }
        if (presses == 2) {
            return 7;
        }
        return 8;
    }
}

public class Problem672 {
    public static void main(String[] args) {
        Solution672 solution = new Solution672();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of bulbs (n): ");
        int n = sc.nextInt();
        System.out.print("Enter the number of presses: ");
        int presses = sc.nextInt();
        int result = solution.flipLights(n, presses);
        System.out.println("Number of different possible states of the bulbs: " + result);
        sc.close();
    }
}