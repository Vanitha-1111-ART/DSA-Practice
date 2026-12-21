import java.util.*;
public class Seat{
    public static void main(String[] args){
       ArrayList<HashMap<Character,Integer>> ans=new ArrayList<>();
       int[] se={1,2,3};
       char[] person={'A','B','C'};
       boolean[] used=new boolean[se.length]; 
       back(ans,se,person,used,new HashMap<>());
       System.out.println(ans);

    }
    public static void back( ArrayList<HashMap<Character,Integer>> ans,int[] se, char[] person,boolean[] used,HashMap<Character,Integer> map){
        if(map.size()==se.length){
            ans.add(new HashMap<>(map));
            return;
        }
        for(int i=0;i<se.length;i++){
            if(used[i]){
                continue;
            }
            used[i]=true;
            map.put(person[i],se[i]);

            back(ans,se,person,used,map);

            map.remove(person[i]);
            used[i]=false;
        }
    }
}