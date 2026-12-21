import java.util.*;
public class Nnumbers{
    public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      Printer(n);
    }
    public static void Printer(int n){
        if(s>n){
            return;
        }
        System.out.println(s);
        Printer(n,s+1);
    }
}