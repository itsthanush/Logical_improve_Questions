import java.util.*;
public class Pair_wrap {
    public static void main(String args[]){

        String s="1a2b3c4d5";
        int pair_count=0;

        for(int i=1;i<s.length() - 1;i++){
            char prev=s.charAt(i - 1);
            char curr=s.charAt(i);
            char next=s.charAt(i + 1);


            if(Character.isDigit(prev) && Character.isLowerCase(curr) && Character.isDigit(next)){
                pair_count++;
            }
        }

        System.out.print(pair_count);


    }
}
