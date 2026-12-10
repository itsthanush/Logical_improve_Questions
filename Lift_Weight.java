import java.util.*;
public class Lift_Weight {
    public static void main(String[] args){

        int count=0;
        int weight=8;
        int [] arr={4,3,5,1,1,2};

        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            if(weight >= arr[i]){
                weight=weight - arr[i];
                count++;
            }
        }

        System.out.print(count);


    }
}
