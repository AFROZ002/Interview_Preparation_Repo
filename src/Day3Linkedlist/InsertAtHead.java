//package Day3Linkedlist;
//
//class Node {
//    int data;
//    Node next;
//
//    Node(int data, Node next) {
//        this.data = data;
//        this.next = next;
//    }
//}
//
//public class InsertAtHead {
//
//    public static Node insertAtHead(Node head, int val) {
//        return new Node(val, head);
//    }
//
//    public static Node convertArrToLL(int[] arr) {
//        Node head = new Node(arr[0], null);
//        Node temp = head;
//        for (int i = 1; i < arr.length; i++) {
//            temp.next = new Node(arr[i], null);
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
//        head = insertAtHead(head, 100);
//        printLL(head);
//    }
//}
