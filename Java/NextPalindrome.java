import java.util .*;
public class Hello {

public static void main(String[] args) {
//Your Code Here
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
n=n+1;
for( ;; ){
String s = String.valueOf(n);
StringBuilder rev = new StringBuilder(s).reverse().toString();
if(s.equals(rev)){
System.out.print1n(s);
break;

n++;

}
