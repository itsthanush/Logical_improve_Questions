import java.util.*;
public class Remove_Stars {
    public static void main(String[] args){

        String s = "abc*d**e";
        Stack<Character>stack=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(!stack.isEmpty() && ch=='*'){
                stack.pop();
            }
            else{
                stack.push(ch);
            }

        }
        System.out.print(stack);

    }
}
