//Given an integer array and an integer K, calculate the sum of all groups
// containing exactly K consecutive
//identical elements.

import java.util.*;
public class Sum_of_consecutive_repeats {

    static int SumOfRepeat(int[] input1,int k){
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int i=0;i<input1.length;i++){
            map.put(input1[i],map.getOrDefault(input1[i],0) + 1);
        }

        //now we need to check the kth repeating values to sum them
        int sum=0;
        //for both key and values
        for(Map.Entry<Integer,Integer>entry:map.entrySet()){
            //check the condition
            if(entry.getValue() == k){
                sum+=entry.getKey() * k;
            }
        }

        return sum;

    }


    public static void main(String[] args){
        int[] input1={2,2,3,3,3,4,4,5};
        int k=2;
        //int k=3;//testing sum=9;
        System.out.print(SumOfRepeat(input1,k));
    }
}
