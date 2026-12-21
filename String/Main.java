import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        
        int n=sc.nextInt();
        int k=str.length();
        int i=0;
        int j=0;
        Set<Character> set = new HashSet<>(Arrays.asList('a','e','i','o','u'));
        int s=0,e=0;
        int max=Integer.MIN_VALUE;int c=0;
        while(i<k && j<k){
            
            if(!set.contains(str.charAt(j))){
               c++;
            }
            if(c>n){
               if(j-i >max){
                max=j-i;
                s=i;
                e=j-1;
               }
                i++;
                j=i;
                c=0;
            }
            j++;
        }
        System.out.println("MaxLength"+"->"+max+"," +"Start"+"->"+s+","+"End"+"->"+e);
    }
}