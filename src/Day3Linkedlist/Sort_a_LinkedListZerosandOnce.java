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
//public class Sort_a_LinkedListZerosandOnce {
//    public  static  Node sortZeroOneTwo(Node head){
//        if(head==null || head.next!=null){
//            return head;
//        }
//
//        Node zeroDummy=new Node(-1);
//        Node oneDummy=new Node(-1);
//        Node twoDummy=new Node(-1);
//
//        Node zt=zeroDummy;
//        Node ot=oneDummy;
//        Node tt=twoDummy;
//
//        Node temp=head;
//
//        while(temp!=null){
//
//            if(temp.data==0){
//                zt.next=temp;
//                zt=zt.next;
//
//            }
//            else if(temp.data==1){
//                ot.next=temp;
//                ot=ot.next;
//            }
//            else {
//                tt.next=temp;
//                tt=tt.next;
//
//            }
//            temp=temp.next;
//
//        }
//        if(oneDummy.next!=null){
//            zt.next=oneDummy.next;
//        }
//        else {
//            zt.next=twoDummy.next;
//        }
//        ot=twoDummy.next;
//
//        Node newHead=null;
//        if (zeroDummy.next != null) newHead = zeroDummy.next;
//        else if (oneDummy.next != null) newHead = oneDummy.next;
//        else newHead = twoDummy.next;
//
//        return newHead;
//
//
//
//
//
//    }
//    public static  Node convertarrtoSLL(int [] arr){
//
//    Node  head=new Node(arr[0]);
//
//    Node temp=head;
//    for(int i=1;i< arr.length;++i){
//        temp.next=new Node(arr[i]);
//        temp=temp.next;
//
//    }
//    return head;
//
//    }
//    public static void printLL(Node head) {
//        while (head != null) {
//            System.out.print(head.data + " -> ");
//            head = head.next;
//        }
//        System.out.println("null");
//    }
//    public  static  Node sortsll(Node head){
//        int cntzero=0;
//        int cntone=0;
//        int cnttwo=0;
//
//        Node temp=head;
//
//        while(temp!=null){
//            if(temp.data==0){
//                cntzero++;
//
//            }
//            else if (temp.data==1){
//                cntone++;
//            }
//            else {
//                cnttwo++;
//
//            }
//            temp=temp.next;
//
//        }
//         temp=head;
//
//        while(temp!=null){
//            if(cntzero>0){
//                temp.data=0;
//                cntzero--;
//            }
//            else if (cntone>0){
//                temp.data=1;
//                cntone--;
//            }
//            else {
//                temp.data=2;
//                cnttwo--;
//            }
//            temp=temp.next;
//        }
//        return head;
//
//    }
//    public static void main(String[] args) {
//        int [] arr=new int[]{1,0,1,2,0,2,1};
//
//        Node head=convertarrtoSLL(arr);
//        System.out.println("Before the ll");
//        printLL(head);
//
//
////        Node head2=sortsll(head);
//
//
//
////        printLL(head2);
//
//Node head3=sortZeroOneTwo(head);
//        System.out.println("After the LL");
//printLL(head3);
//
//    }
//}
