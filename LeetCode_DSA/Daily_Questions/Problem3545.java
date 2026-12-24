//Daily Question : 22/12/26
//3545.Minimum Deletions for At Most K Distinct Characters
//Approach:1.  create a hashmap to store the frequency of each character in the string
//         2.  while the size of the hashmap is greater than k, find the minimum frequency in the hashmap and remove that character from the hashmap
//         3.  keep track of the number of deletions made and return that value
//         4.  Time Complexity: O(n) as we are traversing the string once and performing constant time operations
//         5.  Space Complexity: O(n) as we are creating a hashmap to store the frequency of each character in the string



package Daily_Questions;
import java.util.HashMap;
import java.util.Collections;
import java.util.Scanner;

class Solution3545 {
    public int minDeletion(String s, int k) {
        int del=0;
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i=0;i<s.length();i++) {
            char x = s.charAt(i);
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
         while (map.size() > k) {
            int min = Collections.min(map.values());
            map.values().remove(min);
            del += min;
        }
        return del;
    }
}

public class Problem3545 {
    public static void main(String[] args) {
        Solution3545 solution = new Solution3545();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = sc.nextLine();
        System.out.print("Enter the value of k: ");
        int k = sc.nextInt();
        int result = solution.minDeletion(s, k);
        System.out.println("Minimum deletions for at most " + k + " distinct characters: " + result);
        sc.close();
    }
}