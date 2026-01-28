//package Day3Linkedlist;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//
//class Node {
//    int data;
//    Node next;
//
//    Node(int data) {
//        this.data = data;
//        this.next = null;
//    }
//}
//
//
//public class Odd_Even_SLL {
//    public static Node convertArrToLL(int[] arr) {
//        Node head = new Node(arr[0]);
//        Node mover = head;
//
//        for (int i = 1; i < arr.length; i++) {
//            Node temp = new Node(arr[i]);
//            mover.next = temp;
//            mover = mover.next;
//        }
//        return head;
//    }
//    public static  Node oddEvenBruteForceBetter(Node head){
//        if(head==null || head.next==null){
//            return head;
//        }
//
//        ArrayList<Integer>l5=new ArrayList<>();
//
//        Node temp=head;
//        while(temp!=null ){
//            l5.add(temp.data);
//
//            if(temp.next==null){
//                break;
//            }
//            temp=temp.next.next;
//        }
//        temp=head.next;
//        while(temp!=null){
//            l5.add(temp.data);
//            if(temp.next==null) {
//
//                break;
//            }
//           temp=temp.next.next;
//        }
//        temp=head;
//        int i=0;
//        while(temp!=null){
//            temp.data=l5.get(i++);
//            temp=temp.next;
//        }
//        return head;
//
//
//
//
//    }
//    public static void printLL(Node head) {
//        Node temp = head;
//        while (temp != null) {
//            System.out.print(temp.data + " -> ");
//            temp = temp.next;
//        }
//        System.out.println("null");
//    }
//
//    public static Node oddEvenOptimal(Node head) {
//
//        if(head==null || head.next==null){
//            return head;
//        }
//
//
//        Node   evenIndex=head;
//        Node oddIndex=head.next;
//        Node  oddStart=oddIndex;
//
//        while(oddIndex!=null && oddIndex.next!=null){
//
//            evenIndex.next=evenIndex.next.next;
//            evenIndex=evenIndex.next;
//
//            oddIndex.next=oddIndex.next.next;
//            oddIndex=oddIndex.next;
//
//
//
//
//        }
//        evenIndex.next=oddStart;
//        return head;
//
//
//
//
//
//    }
//        public static void main(String[] args) {
//        int [] arr=new int[]{1,4,5,3,2,6};
//        Node head = convertArrToLL(arr);
//        System.out.print("Before: ");
//        printLL(head);
////
////     Node head2=   oddEvenBruteForceBetter(head);
////        System.out.print("After:  ");
////        printLL(head);
//
//        Node head3= oddEvenOptimal(head);
//        printLL(head3);
//
//
//
//
//
//
//
//
//    }
//}
