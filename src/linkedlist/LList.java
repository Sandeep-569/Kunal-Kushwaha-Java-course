package linkedlist;

public class LList {
    public static void main(String[] args) {
        LL list  = new LL();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        list.insertLast(99);

        //Inset at index 3
        list.display();
        list.insert(100,3);

        list.display();
        System.out.println(list.deleteFirst());

        list.display();
        System.out.println(list.deleteLast());

        list.display();
        System.out.println(list.delete(2));

        list.display();
    }
}
