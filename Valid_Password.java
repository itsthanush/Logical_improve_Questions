import java.util.*;
public class Valid_Password {

    static boolean isValid(String password){

        if(password.length()<8){
            return false;
        }

        boolean upper=false;
        boolean lower=false;
        boolean digit=false;
        boolean spacial_char=false;

        for(char ch:password.toCharArray()){

            if(ch==' '){
                return false;
            }

            if(Character.isUpperCase(ch)){
                upper=true;
            }
            else if(Character.isLowerCase(ch)){
                lower=true;
            }
            else if(Character.isDigit(ch)){
                digit=true;
            }
            else if("!@#$&%^*".indexOf(ch) > 0){
                spacial_char=true;
            }
        }

        return upper && lower && digit && spacial_char;
    }

    public static void main(String[] args){

        String password="Hello@123";

        System.out.print(isValid(password));

    }
}
