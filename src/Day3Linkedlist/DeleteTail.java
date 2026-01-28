//package Day3Linkedlist;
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
//public class DeleteTail {
//
//    public static Node deleteTail(Node head) {
//        if (head == null || head.next == null) return null;
//
//        Node temp = head;
//        while (temp.next.next != null) {
//            temp = temp.next;
//        }
//        temp.next = null;
//        return head;
//    }
//
//    public static Node convertArrToLL(int[] arr) {
//        Node head = new Node(arr[0]);
//        Node temp = head;
//        for (int i = 1; i < arr.length; i++) {
//            temp.next = new Node(arr[i]);
//            temp = temp.next;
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
//
//        head = deleteTail(head);
//        printLL(head);
//    }
//}
//
