package Day1;

import java.util.Arrays;

public class Best_Time_to_Buy_and_Sell_Stock {
    public  static  int btbss(int [] arr, int n){
        int buying=arr[0];
        int profitmax=0;
        for(int i=0;i<n;++i){
            if(arr[i]<buying){
                buying=arr[i];

            }
            else{
                int  profit=arr[i]-buying;
                if(profit>profitmax){
                    profitmax=profit;
                }
            }


        }
        return profitmax;


    }
    public static void main(String[] args) {

        int [] prices=new int[]{7,1,5,3,6,4};
        int n=prices.length;

      int res=  btbss(prices,n);

        System.out.println(res);

    }
}
