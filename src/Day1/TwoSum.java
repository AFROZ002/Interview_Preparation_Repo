package Day1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public  static  int [] TwoSumBrute(int [] arr, int n,int target){

        for(int i=0;i<n-1;++i){
            if(arr[i]+arr[i+1]==target){
                return new int []{i,i+1};

            }

        }
        return new int[]{-1,-1};

    }
    public  static  int [] twoSumOptimise(int []arr, int n, int target){
        Map<Integer, Integer> M5=new HashMap<>();



        for(int i=0;i<n;++i){
            int complement=target-arr[i];
            if(M5.containsKey(complement)){
                return new int[]{M5.get(complement),i};
            }
            M5.put(arr[i],i);
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        int []arr=new int[]{2,7,11,15};
        int n=arr.length;
        int target=9;

     int res[]=   TwoSumBrute(arr,n,target);
        System.out.println(Arrays.toString(res));

        int res2[]=twoSumOptimise(arr, n , target);

        System.out.println(Arrays.toString(res2));


    }
}
