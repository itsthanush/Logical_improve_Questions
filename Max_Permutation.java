import java.util.*;
public class Max_Permutation {


    //factorial of an number function
    public static int factorial(int n){
        if(n==0 || n==1){
            return 1;
        }
        //recursion method to find the factorial of an number
        return n * factorial(n - 1);
    }

    public static void main(String[] args){

        String[] arr={"hello", "ccbc", "aaeiou"};
        int maxPermutation=0;

        for(String s:arr){
            int count=0;

            for(char ch:s.toCharArray()){
                //removing the vowels and counting the reaming characters
                if(ch !='a' && ch !='e' && ch !='i' && ch !='o' && ch !='u'){
                    count++;
                }

                //return the factorial of that length or count of that first string
                int fact=factorial(count);

                //comparing the max value
                if(fact >maxPermutation){
                    maxPermutation=fact;
                }
            }
        }

        System.out.print("max Permutation is:"+maxPermutation);


    }
}
