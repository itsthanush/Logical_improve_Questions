import java.util.*;
public class Decoding {

    static boolean isAlpha(char c){
        return Character.isLetter(c);
    }

    static boolean isDigit(char c){
        return Character.isDigit(c);
    }


    public static void main(String[] args){

        String s="9818ijo5gide2g";

        StringBuilder res=new StringBuilder();
        boolean expectAlphaNum=true;

        for(int i=0;i<s.length() - 1;i++){

            char a=s.charAt(i);
            char b=s.charAt(i + 1);

            if(expectAlphaNum && isAlpha(a) && isDigit(b)){
                res.append(a).append(b);
                expectAlphaNum=false;
            }
            else if(!expectAlphaNum && isDigit(a) && isAlpha(b)){
                res.append(a).append(b);
                expectAlphaNum=true;
            }

        }

            System.out.print(res.toString());

    }
}
