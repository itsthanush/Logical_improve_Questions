import java.util.*;
public class Impact_sum {
    public static void main(String[] args){

        int[] arr={1,2,3,4};
        int threshould=10;//maximum point or limit
        int sum=0;
        int Impact_sum=0;

        List<Integer>list=new ArrayList<>();

        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }

        for(int i=0;i<arr.length;i++){
            Impact_sum=sum - arr[i];

            if(Impact_sum>threshould){
                list.add(Impact_sum);
            }
            else{
                list.add(Impact_sum);
            }

        }

        System.out.print(list);
    }
}
