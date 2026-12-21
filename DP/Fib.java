import java.util.*;
public class Fib{
    static int time;
    static int[] memo;
    public static void main(String[] args){
         int n=5;
         memo=new int[n+1];
         Arrays.fill(memo,-1);
         System.out.println(ans(n)+"->"+time);

    }
    public static int ans(int n){
        time++;
        if(memo[n]!=-1){
            return memo[n];
        }
        if(n<=1){
            memo[n]=n;
            return n;
        }
        int v=ans(n-1)+ans(n-2);
        memo[n]=v;
        return v;
    }
}