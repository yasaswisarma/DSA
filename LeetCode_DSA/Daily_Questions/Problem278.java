// Daily Question : 01/01/2027
// Problem 278 : First Bad Version

package Daily_Questions;
import java.util.Scanner;

class VersionControl {
    int badVersion;

    public VersionControl(int badVersion) {
        this.badVersion = badVersion;
    }

    public boolean isBadVersion(int version) {
        if (version >= badVersion) {
            return true;
        } else {
            return false;
        }
    }
}

class Solution extends VersionControl {

    public Solution(int badVersion) {
        super(badVersion);
    }

    public int firstBadVersion(int n) {
        int low = 1;
        int high = n;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (isBadVersion(mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}

public class Problem278 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the total number of versions (n): ");
        int n = sc.nextInt();

        System.out.print("Enter the first bad version: ");
        int badVersion = sc.nextInt();

        Solution solution = new Solution(badVersion);

        int firstBadVersion = solution.firstBadVersion(n);

        System.out.println("The first bad version is: " + firstBadVersion);

        sc.close();
    }
}