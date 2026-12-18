import java.util.*;
public class Stack_Operations {
    public static void main(String [] args){

        int[] arr={3,1,2,4,8};
        int n=arr.length;

        //stack creation
        Stack<Integer> stack=new Stack<>();
        int power=2;

        for(int i=0;i<n;i++){
            if(!stack.isEmpty() && arr[i] == power * stack.peek()){
                int merge=stack.pop() + arr[i];
                stack.push(merge);
            }
            else{
                stack.push(arr[i]);
            }
        }

        int sum=0;
        for(int num:stack){
            sum+=num;
        }

        System.out.print(stack);
        System.out.print("Total stack elements sum:" + sum);

    }
}
