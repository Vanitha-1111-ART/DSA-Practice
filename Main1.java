//Maximum sum subarray length & subarray
import java.util.*;
public class Main1{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int ms=arr[0];
        int cu=0;
        int e=0,s=0,t=0;
        int ml=0;
        for(int i=0;i<n;i++){
            
            if(cu==0){
                t=i;
            }
            cu+=arr[i];
            if(cu>ms){
                ms=cu;
                s=t;
                e=i;
            }
            if(cu<0){
                cu=0;
            }
        }
        System.out.println("size:"+ (e-s+1));
        for(int i=s;i<=e;i++){
            System.out.print(arr[i]+" "); 
        }
    }
}