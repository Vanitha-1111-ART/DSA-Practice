import java.util.*;
public class Combinationsum{
    static List<List<Integer>> ans=new ArrayList<>();
    public static void main(String[] args){
        int t=9;
        int[] arr={2,2,3};
        back(arr,t,new ArrayList<>(),0);
        System.out.println(ans);
    }
    public static void back(int[] arr,int ta,List<Integer> ar,int s){
        if(ta==0){
            ans.add(new ArrayList<>(ar));
            return;
        }
        for(int i=s;i<arr.length;i++){
            if(i>s && arr[i]==arr[i-1]){
                continue;
            }
            if(arr[i]> ta){
                break;
            }
            ar.add(arr[i]);
            back(arr,ta-arr[i],ar,i);
            ar.remove(ar.size()-1);
        }
    }
}