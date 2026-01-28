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
//public class DeleteKthElement {
//
//    public static Node deleteKth(Node head, int k) {
//        if (k == 1) return head.next;
//
//        int cnt = 1;
//        Node temp = head;
//        Node prev = null;
//
//        while (temp != null) {
//            if (cnt == k) {
//                prev.next = temp.next;
//                break;
//            }
//            prev = temp;
//            temp = temp.next;
//            cnt++;
//        }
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
//        head = deleteKth(head, 3); // delete 3rd element
//        printLL(head);
//    }
//}
//
