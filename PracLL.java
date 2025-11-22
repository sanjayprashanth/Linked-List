package LinkedList;

public class PracLL {

    private Node head;
    private Node tail;
    private int size;

    public PracLL() {
        this.size = 0;
    }

    public int get(int Index){

        if(Index<0 || Index>=size){

            System.out.println("Invalid Index");
            return -1;
        }

        Node temp=head;

        for(int i=1;i<Index;i++){

            temp=temp.next;
        }

        return temp.val;
    }

    public int CountNode(){


        int count=0;

        Node temp=head;

        while(temp!=null){

            temp=temp.next;
            count++;
        }

        return count;
    }

    public boolean Value(int val){

        Node temp=head;

        while(temp!=null){

            if(temp.val==val){

                return true;

            }

            temp=temp.next;
        }

        return false;
    }

    public void DeleteIndex(int Index){

        if(head==null){

            System.out.println("List is Empty");
            return;
        }

        if(Index==0){

            DeleteFirst();
            return;
        }

        if(Index==size-1){

            DeleteLast();
            return;
        }

        Node temp=head;

        for(int i=1;i<Index;i++){

            temp=temp.next;
        }

        temp.next=temp.next.next;
        size--;
    }

    public void DeleteLast(){

        if(head==null){

            System.out.println("List is Empty");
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

    public void DeleteFirst(){

        if(head==null){

            System.out.println("List is Empty");
        }

        head=head.next;

        if(head==null){
            tail=null;
        }

        size--;
    }



    public void Insert(int val,int Index){

        if(Index==0){

            InsertFirst(val);
            return;
        }

        if(Index==size){

            InsertLast(val);
            return;
        }

        Node temp=head;

        for(int i=1;i<Index;i++){

            temp=temp.next;
        }

        Node node=new Node(val,temp.next);

        temp.next=node;
        size++;
    }

    public void InsertLast(int val){

        Node node=new Node(val);

        if(tail==null){

            InsertFirst(val);
            return;
        }

        tail.next=node;
        tail=node;

        size++;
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


        size=size+1;
    }

    private class Node{

        private int val;
        private Node next;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }
}
