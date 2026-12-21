import java.util.*;
public class Subset{
    static List<List<Integer>> ans=new ArrayList<>();
    public static void main(String[] args){
     int[] arr={1,2,3};
     Back(arr,new ArrayList<>(),0);
     System.out.println(ans);
    }
    public static void Back(int[] arr,List<Integer> list,int i){
        if(arr.length==i){
          ans.add(new ArrayList<>(list));
          return;
        }
        list.add(arr[i]);
        Back(arr,list,i+1);
        list.remove(list.size()-1);
        Back(arr,list,i+1);

    }
}