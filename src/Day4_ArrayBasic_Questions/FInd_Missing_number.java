package Day4_ArrayBasic_Questions;

public class FInd_Missing_number {

    public  static int FindMissingBrute(int[] arr, int n) {

        for(int i=1;i<=n;++i){
            boolean flag=false;
            for(int j=0;j<n-1;++j){
                if(arr[j]==i){
                    flag=true;
                    break;
                }
            }
            if(!flag){
                return i;
            }
        }
        return -1;


    }
    public  static int FindMissingOptimal(int [] arr, int n){
        int ExpectedSum=n*(n+1)/2;
        int ActualSum=0;
        for(int i=0;i<n-1;++i){
            ActualSum+=arr[i];

        }
        int missingNumber=ExpectedSum-ActualSum;
        return missingNumber;
    }
    public static void main(String[] args) {

        int [] arr=new int[]{5, 1, 6, 2, 4};
        int n=arr.length+1;

        int res=FindMissingBrute(arr,n);
        System.out.println("Missing Number (Brute Force): "+res);


        int res2=FindMissingOptimal(arr,n);
        System.out.println("Missing Number (Brute Force): "+res2);
    }


}
