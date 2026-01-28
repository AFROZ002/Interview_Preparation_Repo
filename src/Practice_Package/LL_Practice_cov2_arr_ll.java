//package Practice_Package;
//
//
//class Node {
//    int data;
//    Node next;
//
//
//    Node(int data, Node next) {
//         this.data=data;
//         this.next=next;
//
//    }
//    Node(int data) {
//        this.data=data;
//        this.next=null;
//
//    }
//
//
//
//}
//
//public class LL_Practice_cov2_arr_ll {
//    public  static  Node c2l(int [] arr){
//        Node head=new Node(arr[0]);
//        Node mover=head;
//        for(int i=1;i< arr.length;++i){
//            Node temp=new Node(arr[i]);
//            mover.next=temp;
//            mover=mover.next;
//
//        }
//        return head;
//
//    }
//    public static void main(String[] args) {
//        int [] arr=new int []{68,4,6,8};
////        int n=arr.length;
//      Node head=c2l(arr);
////        System.out.println(head.data );;
//
//       Node temp=head;
//       while(temp!=null){
//           System.out.print(temp.data+" ");
//           temp=temp.next;
//
//       }
//
//
//
//
//
//
//    }
//}
