//Stack related problem
import java.util.*;
public class Remove_NonAlphabets {

    static boolean isDigit(char ch){
        return Character.isDigit(ch);
    }

    public static void main(String[] agrs){
        String s="abc2de3";
        Stack<Character>stack=new Stack<>();

        for(int i=0;i<s.length();i++){
            if(!stack.isEmpty() && isDigit(s.charAt(i))){
                    stack.pop();
            }
            else{
                stack.push(s.charAt(i));
            }
        }
        System.out.println(stack);

        //convert the stack into string
        StringBuilder res=new StringBuilder();
        for(char ch:stack){
            res.append(ch);//for string form
        }
        System.out.print("Result as String form:"+res);
    }
}
