//package Day3Linkedlist;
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
//public class CreateLinkedList {
//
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
//
//    public static void printLL(Node head) {
//        while (head != null) {
//            System.out.print(head.data + " -> ");
//            head = head.next;
//        }
//        System.out.println("null");
//    }
//
//    public static void main(String[] args) {
//        int[] arr = {2, 4, 6, 8, 10};
//        Node head = convertArrToLL(arr);
//        printLL(head);
//    }
//}
//
