//Stack related problem
import java.util.*;
public class Divisible_Power {
    public static void main(String[] args){
        int[] arr={2,4,3,6,2};
        Stack<Integer>stack=new Stack<>();

        for(int i=0;i<arr.length;i++){
            //it will repeat the condition checking until it satisfy the condition
            //so that's why we use while
            while(!stack.isEmpty() && arr[i] % stack.peek() ==0){
                int merge=stack.pop() + arr[i];
                stack.push(merge);
            }
            stack.push(arr[i]);
        }

        //for return the max element in the stack
        int max=0;
        for(int num:stack){
            if(num>max){
                max=num;
            }
        }

        System.out.println("stack="+stack);
        System.out.print("Maxi value in stack="+max);

    }
}
