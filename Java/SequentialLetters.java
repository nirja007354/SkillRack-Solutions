
import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String x = sc.next();
        String y = sc.next();
        int count = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == x.charAt(0) &&
                s.charAt(i + 1) == y.charAt(0)) {
                count++;
            }
        }
        System.out.println(count);
    }
}
