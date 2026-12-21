import java.util.*;
public class Setzeromatrix{
    public static void main(String[] args){
        int[][] mat={{1,2,3},{1,0,9},{1,2,3}};
        int m=mat.length;
        int n=mat[0].length;
        boolean fr=false,fc=false;
        for(int i=0;i<m;i++){
            if(mat[0][i]==0){
                fr=true;
            }
        }
        for(int i=0;i<n;i++){
            if(mat[i][0]==0){
                fc=true;
            }
        }
        if(fr){
        for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
              mat[0][j]=0;
               mat[j][0]=0;
        }
        }
        }
    }
}