package Day4_ArrayBasic_Questions;

import java.util.HashMap;
import java.util.HashSet;

public class ContainsDuplicate_UsingHashMap_HashSet {

    public  static  boolean   containsDuplicate(int [] arr){
        HashSet<Integer>st=new HashSet<>();

        for(int num:arr){
            if(st.contains(num)){
                return true;
            }
            st.add(num);
        }
        return false;
    }

    public  static  boolean  containsDuplicate2(int [] arr){
        HashMap<Integer,Integer>m5=new HashMap<>();

        for(int num:arr){
            if(m5.containsKey(num)){
                return true;
            }
            m5.put(num,1);

        }
        return false;
    }


    public static void main(String[] args) {
        int [] arr={29,30,35,48,99,105,1670,29};

        boolean result=containsDuplicate(arr);
        System.out.println("Contains Duplicate: "+result);


        boolean result2=containsDuplicate2(arr);
        System.out.println("Contains Duplicate: "+result);
    }
}
