package LinkedList;

public class CircularLinkedList {

    public static void main(String[] args){

        CLL cll=new CLL();

        cll.Insert(2);
        cll.Insert(4);
        cll.Insert(6);
        cll.Insert(8);
        cll.Insert(10);

        cll.Display();

        cll.Delete(8);

        System.out.println();

        cll.Display();



    }
}
