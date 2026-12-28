import java.util.Scanner;
public class Main{
  public static void main(String[] args){
    Scanner sc = sc.next();
    String s= sc.next();
    if(!s.matches(\\d{2}:\\d{2}){
      System.out.println("INVALIDINPUT");
      return;
    }
    int h = Integer.parseInt(s.substring(0,2));
    int m = Integer.parseInt(s.substring(3,5));
    if(h>24 || m>59 || (h==24 && m!=0){
      System.out.println("INVALIDINPUT");
      return;
    }
    else if(h==24 || h<12){
      System.out.println("AM");
    }
    else{
      System.out.println("PM");
    }
  }
}
    
