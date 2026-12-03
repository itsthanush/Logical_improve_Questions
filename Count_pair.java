import java.util.*;
public class Count_pair {

    static boolean isVowel(char ch){
        return ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'; 
    }

    public static void main(String[] args) {
        
        String s="hello";
        
        int pair_count=0;

        for(int i=0;i<s.length() - 1;i++){
            
            char current =s.charAt(i);
            char next=s.charAt(i + 1);

            
            if(isVowel(current) && !isVowel(next) || !isVowel(current) && isVowel(next)){
                pair_count++;
            }
            

        }
        System.out.print(pair_count);

    }
}