// Problem: 4A - Watermelon
// Platform: Codeforces
// Difficulty: 800
// Date: 11 December 2026
// Verdict: Accepted
// Time Complexity: O(1)
// Auxiliary Space Complexity: O(1)
// Problem: https://codeforces.com/problemset/problem/4/A

import java.util.Scanner;

public class Watermelon {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int weight = scanner.nextInt();

        if (weight % 2 == 0 && weight > 2) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        scanner.close();
    }
}
