package Day1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ConstainsDuplicate {
    public  static  boolean   hasDuplicates(int [] nums, int n){
        Map<Integer, Integer> M5=new HashMap<>();
        for(int arr:nums){
            M5.put(arr,M5.getOrDefault(arr,0)+1);
        }
        for(Map.Entry<Integer,Integer>et:M5.entrySet()) {
            if (et.getValue() > 1) {
                return true;
            }
        }
        return false;
    }

    public  static  boolean hasDuplicates2(int [] nums, int n){
        Set<Integer> st=new HashSet<>();
        for(int num:nums){
            if(st.contains(num)){
                return true;
            }
            st.add(num);
        }
        return false;

    }
        public static void main(String[] args){
        int [] arr=new int[]{1,12,2,1};
        int n=arr.length;

            boolean ans = hasDuplicates(arr,n);

            System.out.println("Contains Duplicate? " + ans);

            boolean ans2= hasDuplicates2(arr,n);

            System.out.println("Contains Duplicate? " + ans2);






    }
}
