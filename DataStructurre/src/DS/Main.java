package DS;

public class Main {
    public static void main(String[] args) {

        Tree<Integer> tree = new LeftTree<>();

//        tree.add("hello");
//        tree.add("haman");
        tree.add(5);
        tree.add(15);
        tree.add(2);
        tree.add(7);

//        System.out.println("Tree : " + tree.print());
//
//        System.out.println("Search 7  : " + tree.search(7));
//        System.out.println("Search 20 : " + tree.search(20));
//
//        System.out.println("Update 5 -> 6 : " + tree.update(5, 6));
//        System.out.println("Tree : " + tree.print());
//
//        System.out.println("Delete 10 : " + tree.delete(10));
        System.out.println("Tree : " + tree.print());
    }
}
