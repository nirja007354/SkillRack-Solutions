
import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] country = new String[n];
        String[] capital = new String[n];
        for(int i = 0; i < n; i++) {
            country[i] = sc.next();
            capital[i] = sc.next();
        }
        String x = sc.next();
        int flag = 0;
        for(int i = 0; i < n; i++) {
            if(country[i].equals(x)) {
                System.out.println(capital[i]);
                flag = 1;
                break;
            }
        }
        if(flag == 0) {
            System.out.println("NONE");
        }

    }
}
Input data containing N countries and their capital will be provided as input. The program
must then print the capital for a given country.

Input Format:
First line will contain the integer value N representing how many country-capital pairs are to
be provided as input.
Next N lines will contain the name of the country and the name of the captial as string values
separated by a space.
The last line will contain the name of the country as a string value for which the capital is to
be printed as output.

Output Format:
First line will contain the capital of the country. If the name of the country is NOT found in the
input data then NONE must be printed as output.

Constraints:
N will be from 2 to 100.
N will be from 2 to 100.
