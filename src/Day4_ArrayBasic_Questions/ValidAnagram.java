package Day4_ArrayBasic_Questions;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {

    public static boolean isAnagram(String s1, String s2) {
        if(s1.length()!=s2.length()){
            return false;
        }
        int [] charCount=new int [26];
        for(int i=0;i<s1.length();++i){
            charCount[s1.charAt(i)-'a']++;
            charCount[s2.charAt(i)-'a']--;
        }
        for(int count:charCount){
            if(count==0){
                return true;
            }
        }
        return false;
    }

    public static boolean isAnagramOptimal(String s1 , String t1){
        if(s1.length()!=t1.length()){
            return false;
        }

        Map<Character, Integer> m5=new HashMap<>();

        for(int i=0;i<s1.length();++i){

            char c1=s1.charAt(i);
            char c2=t1.charAt(i);

            m5.put(c1,m5.getOrDefault(c1,0)+1);
            m5.put(c2,m5.getOrDefault(c2,0)-1);

        }
        for(int count:m5.values()){
            if(count!=0){
                return false;
            }

        }
        return true;

    }
    public static void main(String[] args) {
        String s1="anagram";
        String s2="nagaram";

        boolean result=isAnagram(s1,s2);
        System.out.println("Are the two strings anagrams? "+result);


        boolean result2=isAnagramOptimal("A1@b","b@1B");
        System.out.println("Are the two strings anagrams? "+result2);
    }


}
