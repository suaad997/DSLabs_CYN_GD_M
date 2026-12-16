package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> slist=new SinglyLinkedList<Integer>();
        slist.addFirst(2);
        slist.addFirst(3);
        slist.addFirst(4);
        slist.addFirst(5);
        slist.addLast(6);
        slist.addLast(7);
        slist.removeFirst();
        System.out.println(slist.getFirst());
        System.out.println(slist.getLast());
        slist.display();



    }
}
