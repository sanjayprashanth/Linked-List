package LinkedList;


public class Prac {

    private Node head;
    private Node tail;
    private int size;

    public void DeleteIndex(int index){

        if(head==null){

            System.out.println("Node is Empty");
            return;
        }



        if(index==0){
            DeleteFirst();
            return;
        }

        if(index==size-1){
            DeleteLast();
            return;
        }

        Node temp=head;

        for(int i=1;i<index;i++){

            temp=temp.next;
        }

        temp.next=temp.next.next;
        size--;
    }

    public void DeleteLast(){

        if(head==null){

            System.out.println("Node is Empty");
            return;
        }

        if(head==tail){

            head=null;
            tail=null;
            size--;
            return;
        }

        Node temp=head;

        while(temp.next!=tail){

            temp=temp.next;
        }

        temp.next=null;
        tail=temp;
        size--;

    }

    public int DeleteFirst(){

        int val=head.val;
        head=head.next;

        if(head==null){
            tail=null;
        }

        size--;
        return val;


    }

    public void Insert(int val,int index){

        if(index==0){
            InsertFirst(val);
            return;
        }

        if(index==size){
            InsertLast(val);
            return;
        }

        Node temp=head;

        for(int i=1;i<index;i++) {

            temp = temp.next;
        }

        Node node=new Node(temp.next,val);
        temp.next=node;
        size++;


    }

    public void InsertLast(int val){

        Node node=new Node(val);

        tail.next=node;
        tail=node;
        size++;

        if(tail==null){

            InsertFirst(val);
            return;
        }
    }

    public void Display(){

        Node temp=head;

        while(temp!=null){

            System.out.print(temp.val+ " --> ");
            temp=temp.next;
        }

        System.out.print("END");
    }


    public void InsertFirst(int val){

        Node node=new Node(val);

        node.next=head;

        head=node;

        if(tail==null){
            tail=head;
        }

        size+=1;


    }

    public Prac() {

        this.size=0;
    }

    private class Node{

        private int val;
        private Node next;

        public Node(Node next, int val) {
            this.next = next;
            this.val = val;
        }

        public Node(int val) {
            this.val = val;


        }
    }
}
