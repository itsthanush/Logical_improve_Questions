import javax.swing.*;
import java.util.*;
public class Sum_of_subarray {
    public static void main(String[] args){

        int[] arr={1,2,3};
       int total=0;

        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                total+=sum;
            }
        }

        System.out.print("Total subarray sum:"+total);

    }
}
