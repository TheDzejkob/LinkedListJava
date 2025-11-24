public class Main {
    public static void main(String[] args) {

        LinkedList list = new LinkedList();

        System.out.println("Přidávám prvky: 10, 20, 30");
        list.add(10);
        list.add(20);
        list.add(30);

        System.out.print("Seznam: ");
        list.printList();

        System.out.println("Obsahuje prvek 20? " + list.contains(20));

        System.out.println("Odstraňuji prvek 20...");
        list.remove(20);

        System.out.print("Seznam: ");
        list.printList();

        System.out.println("Velikost seznamu: " + list.size());
    }
}

