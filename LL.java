package LinkedList;


public class LL {

    private Node head;
    private Node tail;
    private int size;

    public LL() {
        this.size = 0;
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


    public void InsertLast(int val){

        if(tail==null){
            InsertFirst(val);
            return;
        }

        Node node=new Node(val);
        tail.next=node;
        tail=node;
        size++;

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

        for(int i=1;i<index;i++){

            temp=temp.next;
        }

        Node node=new Node(temp.next,val);
        temp.next=node;
        size++;
    }

    public void InsertFirst(int val){

        Node node=new Node(val);

        node.next=head;
        head=node;

        if(tail==null){
            tail=head;
        }

        size=size+1;

    }

    public void display(){

        Node temp=head;

        while(temp!=null){

            System.out.print(temp.val+ " --> ");
            temp=temp.next;

        }

        System.out.print("END");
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





