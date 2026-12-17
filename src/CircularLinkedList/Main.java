package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
      CircularLinkedList<String> clist= new CircularLinkedList<String>();
       clist.addFirst("ali");    //  ali mohmmed salman
        clist.addFirst("Mosa");
        clist.addLast("Mohammed");
        clist.addLast("Salman");
        clist.removeFirst();
        System.out.println(clist.getFirst()); //ali
        System.out.println(clist.getLast()); //salman
        clist.diplay(); //ali--> mohmmed-->salman--> fo first ali
        clist.rotate();
        clist.diplay();// mohmmed-->salman-->ali--> fo first mohammed



    }
}
