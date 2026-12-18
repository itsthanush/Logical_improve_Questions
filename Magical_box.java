import java.util.*;
public class Magical_box {
    public static void main(String[] args){
        int[] arr={5,2,4,1,6,3};

        Stack<Integer>stack=new Stack<>();
        for(int i=0;i<arr.length;i++){
            //repeats the condition check until it satisfy the condition
            while(!stack.isEmpty() && arr[i] > stack.peek()){
                stack.pop();
            }
            stack.push(arr[i]);

        }

        System.out.print(stack);

    }
}
