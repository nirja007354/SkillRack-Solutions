
import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int max = 0;
        int result = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = 0; j < n; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }
            if (count > max || (count == max && a[i] < result)) {
                max = count;
                result = a[i];
            }
        }
        System.out.println(result);
    }
}
Given an array of integers of length N, the program must find the value which repeats in
maximum number of times and print the number. In case of ties, choose the smaller number
and print it.

Boundary Conditions:

Length of array N will be from 2 to 100

Input Format:
First line will contain the array of integers of length N separated by one or more spaces.

Output Format:
The integer value which repeats the maximum number of times.

Sample Input/Output:

Example 1:
Input:
10 20 30 20 30 10 30 20

Output:
20
