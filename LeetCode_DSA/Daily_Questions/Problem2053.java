//Daily Question : 30/12/26
//2053. Kth Distinct String in an Array
//Approach:1.  create a LinkedHashSet to store the distinct strings in the order they appear in the array
//         2.  create a HashSet to store the repeated strings
//         3.  traverse the array and add each string to the LinkedHashSet and HashSet accordingly
//         4.  remove all the repeated strings from the LinkedHashSet
//         5.  convert the LinkedHashSet to a List and return the kth distinct string if it exists, otherwise return an empty string
//         6.  Time Complexity: O(n) as we are traversing the array once and performing constant time operations
//         7.  Space Complexity: O(n) as we are creating a LinkedHashSet and HashSet to store the distinct and repeated strings respectively




package Daily_Questions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.Scanner;

class Solution2053 {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashSet<String> set = new LinkedHashSet<>();
        Set<String> repeated = new HashSet<>();
        for (String x : arr) {
            if (!set.add(x)) {
                repeated.add(x);
            }
        }

        set.removeAll(repeated);

        List<String> list = new ArrayList<>(set);
        if(list.size()>=k){
            return list.get(k-1);
        }
        if(list.size()<k){
            return "";
        }
        return "0";
    }
}

public class Problem2053 {
    public static void main(String[] args) {
        Solution2053 solution = new Solution2053();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of strings in the array: ");
        int n = sc.nextInt();
        String[] arr = new String[n];
        System.out.println("Enter the strings:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }
        System.out.print("Enter the value of k: ");
        int k = sc.nextInt();
        String result = solution.kthDistinct(arr, k);
        System.out.println("The " + k + "th distinct string in the array is: " + result);
        sc.close();
    }
}
