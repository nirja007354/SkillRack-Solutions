
import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int x = sc.nextInt();
        int y = sc.nextInt();
        char a = s.charAt((x - 1) % s.length());
        char b = s.charAt((y - 1) % s.length());
        if(a == b) {
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }
    }
}
