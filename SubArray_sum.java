//leetcode 3392:
//Given an integer array nums, return the number of subarrays of length 3
//such that the sum of the first and third numbers equals exactly half of the second number.
//
//Example 1:
//
//Input: nums = [1,2,1,4,1]
//
//Output: 1
//
//Explanation:
//
//Only the subarray [1,4,1] contains exactly 3 elements where the sum of the first and
//third numbers equals half the middle number.


public class SubArray_sum {
    public static void main(String[] args){

        int[] nums={1,2,1,4,1};
        //here the length of the subarray is default 3
        int count=0;

        for(int i=0;i<nums.length - 2;i++){
            if(2*(nums[i] + nums[i + 2]) == nums[i + 1]){
                count++;
                System.out.println(nums[i] + "," + nums[i + 1]+ "," + nums[i + 2]);
            }
        }
        System.out.print("The no of subarray that first and thrid value sum is " +
                "equal to the half of second val:"+count);

    }
}
