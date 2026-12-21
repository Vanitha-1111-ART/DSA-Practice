import java.util.*;
/*
public class Arr{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int i=0;
        if(n%2!=0){
                while(i<n-1){
                int temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
                    i+=2;
                }
        }
        else{
            while(i<n){
                int temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
                    i+=2;
                }

        }
      System.out.println(Arrays.toString(arr));
        
    }
}*/

public class Arr{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n*n];
        for(int i=0;i<arr.length;i++){
            arr[i]=i+1;
        }
        int[][] mat=new int[n][n];
        int k=0;
        for(int i=0;i<n;i++){
            mat[0][i]=arr[k];
            k++;
        }
        k--;
        for(int i=0;i<n;i++){
            mat[i][n-1]=arr[k];
            k++;
        }
        k--;
        for(int i=n-1;i>=0;i--){
            mat[n-1][i]=arr[k];
            k++;
        }
        k--;
        for(int i=n-1;i>0;i--){
            mat[i][0]=arr[k];
            k++;
        }
       // k--;
        for(int i=1;i<n;i++){
           if(i%2!=0){
             for(int j=1;j<n;j++){
                 if(mat[i][j]==0){
                    mat[i][j]=arr[k];
                    k++;
                 }
             }
           }
           else{
              for(int j=n-1;j>0;j--){
                 if(mat[i][j]==0){
                    mat[i][j]=arr[k];
                    k++;
                 }
             }
           }
        }

      System.out.println(Arrays.deepToString(mat));
        
    }
}