package Day3Linkedlist;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}


public class Remove_Nth_Node_from_the_endBruteForce {
    public  static  Node c2arr(int [] arr){

        Node head=new Node(arr[0]);

        int n=arr.length;
        Node temp=head;


        for(int i=1;i<n;++i){
            temp.next=new Node(arr[i]);
            temp=temp.next;
        }
        return head;
    }
    public static void printLL(Node head) {
        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public  static  Node deleteNthfromBack(Node head, int k){
        Node temp=head;
        int cnt=0;

        while(temp!=null){
            cnt++;
            temp=temp.next;


        }
        if(cnt==k){
           Node  NewHead=head.next;
           return NewHead;
        }
        int res=cnt-k-1;
        temp=head;



     while(temp!=null && res>0){
         temp=temp.next;
         res--;
     }
     if(temp!=null && temp.next.next!=null){
         temp.next=temp.next.next;
     }
     return head;


    }
    public  static  Node Remove_Nth_Node_from_the_endBetter(Node head, int k){
        Node fast=head;
        for(int i=0;i<k;++i){
            fast=fast.next;
        }
        Node slow=head;
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        Node deleteNode=slow.next;
        slow.next=slow.next.next;

        return head;
    }
    public static void main(String[] args) {
        int [] arr=new int []{2,4,7,10,20,30,25};
        int k=2;
        Node head=c2arr(arr);
        printLL(head);
//
//        System.out.println("after deletion ");
//        Node head2=deleteNthfromBack(head,k);
//        printLL(head2);


        System.out.println("after deletion ");
        Node head3=Remove_Nth_Node_from_the_endBetter(head, k);
        printLL(head3);



    }
}
