package Day2;

import java.util.Locale;

public class Valid_Palindrome {
    public  static  boolean VP(String s){
        s=s.toLowerCase();
        s=s.replaceAll("[^a-z0-9]","");
        int n=s.length();

        for(int i=0;i<n/2;++i){
            if(s.charAt(i)!=s.charAt(n-1-i)){
                return false;

            }


        }
        return true;

    }

    public  static  boolean vpw(String s){


        s=s.toLowerCase();
        s=s.replaceAll("[^a-z0-9]","");
        int n=s.length();

        int low=0;
        int high=n-1;

        while(low<high){
            if(s.charAt(low)!=s.charAt(high)){
                return false;
            }

            low++;
            high--;


        }
        return true;

    }

    public static void main(String[] args) {

        String s = "A man, a plan, a canal: Panama";

//        String s="race a car";
//        String s="";

//        System.out.println(  VP(s));

        System.out.println(vpw(s));




    }
}
