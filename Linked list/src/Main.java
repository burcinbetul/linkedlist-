//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add(1,0);
        ll.add(2,1);
        ll.add(3,2);
        ll.add(4,3);
        ll.print();
        System.out.println();
        ll.add(5,2);
        ll.print();
        System.out.println();
        ll.remove(2);
        ll.print();

    }
}