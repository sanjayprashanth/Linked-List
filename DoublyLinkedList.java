package LinkedList;

public class DoublyLinkedList {

    public static void main(String[] args) {

        DLL dll=new DLL();

        dll.InsertFirst(10);
        dll.InsertFirst(15);
        dll.InsertFirst(20);
        dll.InsertFirst(25);
        dll.InsertLast(30);
        dll.InsertLast(35);
        dll.InsertLast2(40);
        dll.InsertLast2(45);


        dll.Display();

        dll.InsertAfter(15,12);

        System.out.println();

        dll.Display();















    }
}
