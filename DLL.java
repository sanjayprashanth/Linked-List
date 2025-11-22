package LinkedList;

public class DLL {

    private Node head;
    private Node tail;
    private int size;

    public DLL() {
        this.size=0;
    }

    public void InsertAfter(int after,int val){

        Node p=Find(after);

        if(p==null){

            System.out.println("Node is Empty");
            return;
        }

        Node node=new Node(val);

        node.next=p.next;
        p.next=node;
        node.prev=p;

        if(node.next!=null){

            node.next.prev=node;
        }

    }


    public Node Find(int value){

        Node node=head;

        while(node!=null){

            if(node.val==value){

                return node;
            }
            node=node.next;
        }

        return null;
    }

    public void InsertLast(int val){

        Node node=new Node(val);

        node.prev=tail;
        node.next=null;

        if(tail!=null){

            tail.next=node;
        }

        tail=node;

        if(head==null){

            head=tail;
        }
        size++;
    }

    //If Tail is not given or we can't use Tail

    public void InsertLast2(int val){

        Node node=new Node(val);

        Node last=head;

        node.next=null;

        if(head==null){

            node.prev=null;
            head=node;
            return;
        }


        while(last.next!=null){

            last=last.next;
        }

        last.next=node;
        node.prev=last;

        size++;


    }



    public void InsertFirst(int val){

        Node node=new Node(val);

        node.next=head;
        node.prev=null;

        if(head!=null){

            head.prev=node;
        }

        head=node;

        if(tail==null){

            tail=head;
        }

        size++;
    }

    public void Display(){

        Node temp=head;

        while(temp!=null) {

            System.out.print(temp.val+ "-->");
            temp=temp.next;

        }

        System.out.print("END");
    }

    public void DisplayRev(){

        Node temp=tail;

        while(temp!=null){

            System.out.print(temp.val+ "-->");
            temp=temp.prev;
        }

        System.out.print("START");
    }


    private class Node{

        private int val;
        private Node next;
        private Node prev;


        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next, Node prev) {
            this.val = val;
            this.next=next;
            this.prev = prev;

        }
    }

}
