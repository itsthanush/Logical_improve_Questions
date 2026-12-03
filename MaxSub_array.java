import java.util.*;

public class MaxSub_array {

    static int maxSubarray(int[] arr,int k){
        int wSum=0;
        int Maxsum= Integer.MIN_VALUE;

        //first sum the elements of the window
        for(int i=0;i<k;i++){
            wSum+=arr[i];
        }

        Maxsum=wSum;

        //next slide the window to next by substracting the last elemnet and adding the first elements
        for(int i=k;i<arr.length;i++){
            wSum=wSum -arr[i - k] + arr[i];
            Maxsum=Math.max(Maxsum,wSum);
        }

        return Maxsum;
    }

    public static void main(String[] args){

        int[] arr={2,9,31,-4,21,7};
        int k=3;

        System.out.print(maxSubarray(arr,k));
    }
}
