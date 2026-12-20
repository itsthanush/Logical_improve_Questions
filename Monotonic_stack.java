import java.util.*;
public class Monotonic_stack {
    public static void main(String[] args){
        int[] arr={5,2,3,6};

        Stack<Integer>stack=new Stack<>();

        int count=0;//to count the no of elements are removed
        for(int i=0;i<arr.length;i++){
            //repeat until the condition satisfy
            //so we use while loop
            while(!stack.isEmpty() && stack.peek() < arr[i]){
                stack.pop();
                count++;
            }
            stack.push(arr[i]);
        }

        System.out.println(stack);
        System.out.print(count);
    }
}
