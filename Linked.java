package LinkedList;

public class Linked {

    public static void main(String[] args) {

        LL list=new LL();

        list.InsertFirst(3);
        list.InsertFirst(5);
        list.InsertFirst(7);
        list.InsertFirst(10);
        list.InsertLast(15);
        list.Insert(20,3);

        list.display();

        System.out.println();

        System.out.println(list.DeleteFirst());







        list.display();





    }
}
