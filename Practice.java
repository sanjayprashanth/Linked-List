package LinkedList;

public class Practice {

    public static void main(String[] args) {

        PracLL PLL=new PracLL();

        PLL.InsertFirst(1);
        PLL.InsertFirst(2);
        PLL.InsertFirst(3);
        PLL.InsertFirst(4);
        PLL.InsertFirst(5);
        PLL.InsertLast(6);
        PLL.Insert(12,3);
        //PLL.DeleteFirst();
       // PLL.DeleteIndex(3);

       // System.out.println(PLL.CountNode());

        System.out.println(PLL.Value(1));

        PLL.Display();

        //PLL.DeleteLast();

        System.out.println();

        System.out.println(PLL.get(2));



        PLL.Display();





    }
}
