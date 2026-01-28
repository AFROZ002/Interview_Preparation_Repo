package Day2;

public class Remove_Duplicates_From_Sorted_Array {
    public  static  int RDFSA(int [] arr, int n){
        int slow=0;

        for(int fast=1;fast<n;++fast){
            if(arr[slow]!=arr[fast]){

                slow++;

                arr[slow]=arr[fast];

            }
        }
        return slow+1;

    }
    public static  int RDFSA2(int []arr, int n){
        int j=1;
        for(int i=1;i<n;++i){
            if(arr[i]!=arr[j-1]){
                arr[j]=arr[i];
                j++;
            }
        }
        return j;
    }
    public static void main(String[] args) {
        int [] arr=new int[]{0,0,1,1,1,2,2,3,3,4};
        int n=arr.length;
//       int res =RDFSA(arr,n);
//        System.out.println(res);

        int res1 =RDFSA2(arr,n);
        System.out.println(res1);
    }
}
