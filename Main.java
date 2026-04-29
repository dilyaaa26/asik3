import java.util.Random;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- Testing HashTable ---");
        MyHashTable<MyTestingClass, String> table = new MyHashTable<>(11);
        Random random = new Random();

        for (int i = 0; i < 10000; i++) {
            MyTestingClass key = new MyTestingClass(random.nextInt(1000), "Student" + i);
            table.put(key, "Value" + i);
        }

        table.printBucketSizes();
        System.out.println("Total size of HashTable: " + table.size());
        System.out.println();

        System.out.println("--- Testing BST ---");
        BST<Integer, String> tree = new BST<>();

        tree.put(50, "Root");
        tree.put(30, "Left Node");
        tree.put(70, "Right Node");
        tree.put(20, "Leaf 1");
        tree.put(40, "Leaf 2");

        System.out.println("BST size: " + tree.size());

        System.out.println("In-order traversal:");
        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }

        System.out.println("\nDeleting key 30...");
        tree.delete(30);

        System.out.println("BST size after delete: " + tree.size());
        System.out.println("Traversal after delete:");
        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
    }
}