package LinkedList;

public class Main {

    public static void main(String[] args) {

        Prac pr=new Prac();

        pr.InsertFirst(10);
        pr.InsertFirst(15);
        pr.InsertFirst(20);
        pr.InsertFirst(25);
        pr.InsertLast(20);
        pr.Insert(17,3);

        pr.Display();

        System.out.println();

        System.out.println(pr.DeleteFirst());


        pr.Display();

        System.out.println();

        pr.DeleteLast();

        pr.Display();

        System.out.println();

        pr.DeleteIndex(1);

        pr.Display();








    }
}
