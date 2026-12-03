import java.util.*;
public class Reverse_array {

    static int[] reverse(int[] arr){
        int left=0;
        int right= arr.length - 1;

        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        return arr;
    }


    public static void main(String[] args){

        int[] arr={1,2,3,10,20,30};
        int mid=arr.length / 2;

        int left_sum=0;
        int right_sum=0;

        for(int i=0;i<mid;i++){
            left_sum+=arr[i];
        }

        for(int i=mid;i<arr.length;i++){
            right_sum+=arr[i];
        }


        if(left_sum<right_sum){
            System.out.println(Arrays.toString(reverse(arr)));
        }
        else{
            System.out.println("Array can not be reversed");
        }


        System.out.println("Left sum:"+left_sum);
        System.out.println("Right sum:"+right_sum);


    }
}
