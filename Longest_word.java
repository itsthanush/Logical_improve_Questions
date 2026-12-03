import java.util.*;
public class Longest_word {

    static boolean isVowel(char ch){
        return  ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u';
    }

    public static void main(String[] args){

        String s="i am enjoying online education";
        String[] words=s.split(" ");

        int max_len=0;
        String max_word="00";

        for(int i=0;i<words.length;i++){

            char frist=words[i].charAt(0);
            int len = words[i].length();

            if(isVowel(frist) && len%2==0){
                if (len > max_len) {
                    max_len = len;
                    max_word = words[i];
                }
            }


        }

        System.out.println(max_len);
        System.out.println(max_word);


    }
}
