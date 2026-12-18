import java.util.*;
public class Destrory_adj {
    public static void main(String[] args){

        int[] arr={4,5,-5,-4,8,2};
        Stack<Integer>stack=new Stack<>();

        for(int i=0;i<arr.length;i++){
            if(!stack.isEmpty() && (stack.peek() + arr[i] ==0)){
                stack.pop();
            }
            else{
                stack.push(arr[i]);
            }
        }

        System.out.print(stack);

    }
}
