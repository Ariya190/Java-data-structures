public class Main {
    public static void main(String[] args) {
        MyArrayList<String> packets = new MyArrayList<>();

        System.out.println("=== Testing Dynamic Growth (2x Strategy) ===");
        for (int i = 1; i <= 10; i++) {
            packets.add("Packet-" + i);
            System.out.printf("Added Packet-%d | Size: %d | Capacity: %d%n",
                    i, packets.size(), packets.capacity());
        }

        System.out.println("\nCurrent List: " + packets);
        System.out.println("\n=== Testing Removal & Auto-Shrinking ===");
        while (packets.size() > 2) {
            String removed = packets.remove(0);
            System.out.printf("Removed %s | Size: %d | Capacity: %d%n",
                    removed, packets.size(), packets.capacity());
        }
    }
}
