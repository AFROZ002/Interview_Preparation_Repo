package Day4_ArrayBasic_Questions;

public class Rotate_Array_By_K_Palace {


    public static  void  reverse(int [] arr, int start, int end){
        int n=arr.length;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }

    }
    public  static  void RightrotateArrayBy_One_Palace(int [] arr, int k){
        int n=arr.length;

        for(int i=0;i<k;++i){
            int Temp=arr[n-1];
            for(int j=n-1;j>0;--j){
                arr[j]=arr[j-1];
            }
            arr[0]=Temp;
        }
    }
    public  static  void LeftRotateBy1Palce(int [] arr, int k){
        int n=arr.length;

        int temp=arr[0];

        for(int i=1;i<n;++i){
            arr[i-1]=arr[i];
        }
        arr[n-1]=temp;

    }
    public  static  void  LeftRotatebyDPalace(int [] arr, int d){
        int n= arr.length;
        d=d%n;

        int temp[]=new int[d];
        for(int i=0;i<d;++i){
            temp[i]=arr[i];
        }
        for(int i=d;i<n;++i){
            arr[i-d]=arr[i];
        }
        int j=0;
        for(int i=n-d;i<n;++i){
            arr[i]=temp[j++];
        }

    }

    public static void RightrotateByDpalace(int[] arr, int d) {
        int n = arr.length;
        d = d % n;

        int[] temp = new int[d];

        // Step 1: copy last d elements
        for (int i = 0; i < d; ++i) {
            temp[i] = arr[n - d + i];
        }

        // Step 2: shift remaining elements to the right
        for (int i = n - d - 1; i >= 0; --i) {
            arr[i + d] = arr[i];
        }

        // Step 3: copy temp to front
        for (int i = 0; i < d; ++i) {
            arr[i] = temp[i];
        }
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7};
        int d = 3;
//        RightrotateArrayBy_One_Palace(arr,k);
//        for(int i=0;i<arr.length;++i){
//            System.out.print(arr[i]+" ");
//        }

//        LeftRotateBy1Palce(arr,k);
//        for(int i=0;i<arr.length;++i){
//
//            System.out.print(arr[i]+" ");
//        }

//
//        LeftRotatebyDPalace(arr, k);
//        for (int i = 0; i < arr.length; ++i) {
//            System.out.print(arr[i] + " ");
//        }

        RightrotateByDpalace(arr, d);
        System.out.println();
        for (int i = 0; i < arr.length; ++i) {
            System.out.print(arr[i] + " ");
        }

        int n=arr.length;
        reverse(arr,0,n-d-1);
        reverse(arr,n-d,n-1);
        reverse(arr,0,n-1);
        for(int i=0;i<n;++i){
            System.out.print(arr[i]+" ,");
        }
    }

}
