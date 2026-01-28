package Day4_ArrayBasic_Questions;

import java.util.Arrays;

public class FindLargest_smallest_Pattern {
    public  static  int Largest(int[] arr, int n){
        int largest=arr[0];
        for(int i=0;i<n;++i){
            if(arr[i]>largest){
//                System.out.println("Current Largest: "+largest);
                largest=arr[i];
            }

        }
        return largest;

    }

    public  static  int Smallest(int []arr, int n){
        if(arr==null || arr.length==0){
            throw new IllegalArgumentException("Array is empty or null");
        }
        int smallest=arr[0];
        for(int i=0;i<n;++i){
            if(arr[i]<smallest  ){
                System.out.println("Current Smallest: "+smallest);
                smallest=arr[i];
            }
        }
        return smallest;
    }


    public  static  int SecondLargestBrute(int [] arr, int n){

        Arrays.sort(arr);
        int ssl=arr[n-1];
        for(int i=n-1;i>=0;--i){
            System.out.println("Current element: "+arr[i]);
            if(arr[i]!=ssl){

                return arr[i];
            }
        }
        return -1;

    }

    public  static  int SecondLargestBetter(int [] arr, int n){
        int largest=Integer.MIN_VALUE;
        int sle=Integer.MIN_VALUE;
        for(int i=0;i<n;++i){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        for(int i=0;i<n;++i){
            if(arr[i]>sle && arr[i]<largest){
                sle=arr[i];
            }
        }
        return sle;
    }

    public static int SecondLargestOptimal(int[] arr, int n) {
        int largest=Integer.MIN_VALUE;
        int sle=Integer.MIN_VALUE;
        for(int i=0;i<n;++i){
            if(arr[i]>largest){
                sle=largest;
                largest=arr[i];
            }
            else if(arr[i]>sle && arr[i]<largest){
                sle=arr[i];
            }


        }
        return sle;
    }

    public  static  int SecondSmallestOptimal(int [] arr, int n){
        int smallest=Integer.MAX_VALUE;
        int sse=Integer.MAX_VALUE;

        for(int i=0;i<n;++i){
            if(arr[i]<smallest){
                sse=smallest;
                System.out.println("Current Second Smallest: "+sse);
                smallest=arr[i];
                System.out.println("Current Smallest: "+smallest);
            }
            else if(arr[i]<sse && arr[i]>smallest){
                sse=arr[i];
            }
        }
        return sse;
    }
    public  static  int [] Reverse(int [] arr, int n){
        int start=0;
        int end=n-1;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
        return arr;
    }
    public static void main(String[] args) {

        int [] arr=new int[]{10,29,5,67,34,2,89,89,89,67,67,67};
        int n=arr.length;



       int res1=  Largest(arr,n);
        System.out.println("Largest element is: "+res1);


        int res2=Smallest(arr,n);
        System.out.println("Smallest element is: "+res2);


        int res3=SecondLargestBrute(arr,n);
        System.out.println("Second Largest element is: "+res3);



        int res4=SecondLargestBetter(arr,n);
        System.out.println("Second Largest element is: "+res4);



        int res5=SecondLargestOptimal(arr,n);
        System.out.println("Second Largest element is: "+res5);




         int res6=SecondSmallestOptimal(arr,n);
        System.out.println("Second Smallest element is: "+res6);




      int res7[]=  Reverse(arr,n);
        System.out.println("Reversed array is: ");
        for(int i=0;i<n;++i){
            System.out.print(res7[i]+" ");
        }


    }


}
