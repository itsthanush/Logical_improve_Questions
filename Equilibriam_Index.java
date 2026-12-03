//Equilibrium Index of an Array

//Given an array of integers nums, find the equilibrium index of the array.
//
//An equilibrium index is an index such that the sum of elements at lower indices is equal to the sum of elements at higher indices. If no such index exists, return -1. If multiple equilibrium indices exist, return the leftmost (smallest) index.
//
//Example 1: Input: nums = [-7, 1, 5, 2, -4, 3, 0] | Output: 3
//Explanation: At index 3, Left sum = -7 + 1 + 5 = -1, Right sum = -4 + 3 + 0 = -1.
//Example 2: Input: nums = [1, 2, 3] | Output: -1
//Explanation: There is no index that satisfies the condition.

import java.util.*;
public class Equilibriam_Index {
    public static void main(String[] args){

        int[] arr={1,3,5,2,2};
        int leftsum=0;
        int total=0;

        //first sum the entire elements in the array in the total
        for(int i=0;i<arr.length;i++){
            total+=arr[i];
        }

        //next formula rightsum=total - leftsum - arr[i];

        for(int i=0;i<arr.length;i++){
            int rightsum=total - leftsum - arr[i];

            //check if leftsum==rightsumm
            if(leftsum==rightsum){
                //return the index value i;
                System.out.print(i);
                return;
            }
            leftsum+=arr[i];
        }

        //if not having any index
        System.out.print(-1);

    }
}
