package LinkedList;

public class CLL {


    private Node head;
    private Node tail;

    public CLL() {
        this.head=null;
        this.tail=null;
    }

    public void Delete(int val){

        Node temp=head;

        if(temp==null){

            return;
        }

        if(temp.val==val){

            head=head.next;
            tail.next=head;
            return;
        }

        do{
            Node n=temp.next;

            if(n.val==val){

                temp.next=n.next;
                break;
            }

            temp=temp.next;
        }
        while(temp!=head);

    }

    public void Display(){

        Node temp=head;

        if(temp!=null){

            do{

                System.out.print(temp.val+ "-->");
                temp=temp.next;
            }

            while(temp!=head);
        }

        System.out.print("HEAD");
    }
    public void Insert(int val){

        Node node=new Node(val);

        if(head==null){

            head=node;
            tail=node;
            return;
        }

        tail.next=node;
        node.next=head;
        tail=node;


    }

    private class Node{

        private int val;
        private Node next;

        public Node(int val) {
            this.val = val;
        }
    }
}
