public class Main {

    public static void main(String[] args) {
        MyBinarySearchTree<Integer> balancedBst = new MyBinarySearchTree<>();
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) {
            balancedBst.insert(v);
        }
        System.out.println("In-Order (Sorted): " + balancedBst.inOrderTraversal());
        System.out.println("Balanced Tree Height (7 nodes): " + balancedBst.height());
        System.out.println("Contains 40? " + balancedBst.contains(40));

        balancedBst.remove(50);
        System.out.println("After removing root (50): " + balancedBst.inOrderTraversal());
        MyBinarySearchTree<Integer> skewedBst = new MyBinarySearchTree<>();
        for (int i = 1; i <= 7; i++) {
            skewedBst.insert(i * 10);
        }
        System.out.println("Skewed Tree Height (7 nodes): " + skewedBst.height());
    }
}