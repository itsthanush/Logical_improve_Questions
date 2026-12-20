import java.util.*;

//Longest Continuous Increasing Subarray

//Given an unsorted array of integers nums,
//return the length of the longest continuous strictly increasing subarray.

//Example 1: Input: nums = [1, 3, 5, 4, 7] | Output: 3 Explanation: The longest continuous increasing subarray is [1, 3, 5] with length 3.
//Example 2: Input: nums = [2, 2, 2, 2] | Output: 1
//Explanation: Every strictly increasing subarray has length 1.


public class Longest_subarray {
    static int LongestSubarray(int[] nums){
        if(nums.length ==0){
            return 0;
        }

        int maxLength=1;
        int currLength=1;

        for(int i=0;i<nums.length - 1;i++){
            if(nums[i] < nums[i + 1]){
                currLength++;
                maxLength=Math.max(maxLength,currLength);
            }
            else{
                currLength=1;
            }
        }
        return maxLength;

    }

    public static void main(String[] args){

        //int[] nums={1,3,5,4,7};
        //int[] nums={2,2,2,2};
        int[] nums={5, 4, 1, 2, 3};
        //int[] nums={7};


        System.out.print(LongestSubarray(nums));


    }
}
