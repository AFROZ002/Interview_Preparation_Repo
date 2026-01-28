package Practice_Package;
class  Node {
    int data;
    Node next;

    Node(int data, Node next){
        this.data=data;
        this.next=next;
    }
    Node(int data){
        this.data=data;
        this.next=null;
    }
}


public class PracticeProblem {

    public  static  Node createarrToLL(int []arr){
        int n=arr.length;
        Node head=new Node(arr[0]);
        Node mover=head;

        for(int i=1;i<n;++i){
           Node temp=new Node(arr[i]);
           mover.next=temp;
         mover=mover.next;      //  //   increment of  the mover

        }
        return head;
    }
    public  static  void printll(Node head){
        while(head!=null){
            System.out.print(head.data+" ");
            head=head.next;
        }
    }
    public static  Node deleteHead(Node head){
//        Base condition

        if(head==null){
            return null;
        }
        return head.next;


    }
    public static  Node deleteTail(Node head){

//        Base condition

        if(head==null || head.next==null){
            return null;

        }
        Node temp=head;

        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
        return head;


    }
    public  static  Node deleteByKthElement(Node head, int k){

//        Base Condition
        if(k==1){
            return head.next;
        }

        int cnt=1;
        Node temp=head;
        Node prev=null;
        while(temp!=null){
            if(cnt==k){
                prev.next=temp.next;
                break;
            }
            prev=temp;
            temp=temp.next;
            cnt++;
        }
        return head;
    }
    public static void main(String[] args) {
        int [] arr=new int[]{2,4,6,10,20,30,68,90};
       Node head=createarrToLL(arr);
//       printll(head);
//     Node head1=   deleteHead(head);
//     printll(head1);

//     Node head2=   deleteTail(head);
//     printll(head2);

        int k=3;
        Node head3=deleteByKthElement(head, k);
        printll(head3);









    }
}
