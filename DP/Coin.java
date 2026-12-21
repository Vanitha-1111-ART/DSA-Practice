import java.util.*;
public class  Coin{
    public static void main(String[] args){
        int amount=9;
        int[] coins={2,3,9};
        int n=coins.length;
        int[][] dp=new int[n+1][amount+1];
        for(int i=0;i<n;i++){
            dp[i][0]=1;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=amount;j++){
                dp[i][j]=dp[i-1][j];
                if(j>=coins[i-1]){
                    dp[i][j]+=dp[i][j-coins[i-1]];
                }
            }
        }
        System.out.println(dp[n][amount]);
         System.out.println(Arrays.deepToString(dp));

    }
}