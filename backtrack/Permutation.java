import java.util.*;
public class Permutation{
    public static void main(String[] args){
        int[] arr={1,2,3};
        boolean[] used=new boolean[arr.length];
        List<List<Integer>> ans=new ArrayList<>();
        Per(arr,used,ans,new ArrayList<>());
        System.out.println(ans);
    }
    public static void Per(int[] arr,boolean[] used,List<List<Integer>> ans,List<Integer> list){
        if(list.size()==arr.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(used[i]){
                continue;
            } 
            used[i]=true;
            list.add(arr[i]);
            Per(arr,used,ans,list);

            list.remove(list.size()-1);
            used[i]=false;
        }
        
    }
}