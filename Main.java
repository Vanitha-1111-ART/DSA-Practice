import java.util.*;
public class Main{
    public static void main(String[] args){
        int[] arr={2,1,1,3,5,4,4,4};
        int k=2;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);

        }
        ArrayList<Integer> ar=new ArrayList<>(map.keySet());
        ar.sort((a,b)-> map.get(b)-map.get(a));
        int[] ans=new int[k];
        for(int i=0;i<k;i++){
            ans[i]=ar.get(i);
        }
        System.out.println(Arrays.toString(ans));

        /*
        
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<n;i++){
        int data=sc.nextInt();
        m.merge(data,1,Integer::sum);
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->b[1]!=a[1] ?b[1]-a[1]:b[0]-a[0]);
        for(int a:m.keySet()){
        int arr[]=new int[2];
            arr[0]=a;
            arr[1]=m.get(a);
            pq.offer(arr);
            }
        while(k-->0 && !pq.isEmpty()){
          pq.poll()[0]; //gives only queue
        }
        
        }*/ 

    }
}