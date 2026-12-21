import java.util.*;
public class Knapsack{
    public static void main(String[] args){
        int[] w={1,3,4,5};
        int[] v={1,4,5,7};
        int cap=7;
        int n=w.length;
        int[][] dp=new int[n+1][cap+1];
        for(int i=1;i<=n;i++){
            for(int j=0;j<=cap;j++){
                dp[i][j]=dp[i-1][j]; 
                if(w[i-1]<=j){
                    dp[i][j]=Math.max(dp[i][j],v[i-1]+dp[i-1][j-w[i-1]]);
                }
            }
        }
        System.out.println(dp[n][cap]);
    }
}