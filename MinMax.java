import java.util.*;
public class MinMax{
    public static void main(String[] args){
        int n=4;
        int f=2;
        int[] arr={3,2,1,4};
        Arrays.sort(arr);
        int i=0,j=n;
        int mincost=0;
        int maxcost=0;
        while(j>i){
            int c=0;
            mincost+=arr[i];
            while(c<2){
                c++;
                j--;
            }
            i++;
        }
        i=-1;j=n-1;
        while(j>i){
            int c=0;
            maxcost+=arr[j];
            while(c<2){
                c++;
                i++;
            }
            j--;
        }
        System.out.println("MinimumCost"+" "+mincost);
        System.out.println("MaximumCost"+" "+maxcost);
    }
}