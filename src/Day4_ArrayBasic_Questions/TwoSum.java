package Day4_ArrayBasic_Questions;

import java.util.HashMap;

public class TwoSum {

    public  static  int[] twoSumBrute(int [] arr, int target){
        int n=arr.length;
        for(int i=0;i<n-1;++i){
            for(int j=1;j<n;++j){
                if(arr[i]+arr[j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};

    }

    public static int[] twoSumOptimal(int[] arr, int target) {
        int n=arr.length;
        HashMap<Integer,Integer>m5=new HashMap<>();

        for(int i=0;i<n;++i){
            int complement=target-arr[i];
            if(m5.containsKey(complement)){
                return new int[]{m5.get(complement),i};
            }
            m5.put(arr[i],i);
        }
        return new int[]{-1,-1};



    }
    public static void main(String[] args) {
        int[] arr={2,7,11,15};
        int target=9;
        int[] result=twoSumBrute(arr,target);
        System.out.println("Indices: ["+result[0]+", "+result[1]+"]");


        int[] result1=twoSumOptimal(arr,target);
        System.out.println("Indices: ["+result[0]+", "+result[1]+"]");
    }


}
