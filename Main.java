public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Testing MyHashTable (Network Routing Table) ===");
        MyHashTable<String, String> routingTable = new MyHashTable<>();
        for (int i = 1; i <= 15; i++) {
            routingTable.put("192.168.1." + i, "Gateway-Interface-" + (i % 4));
        }

        System.out.println("Size: " + routingTable.size() + " | Capacity after auto-rehash: " + routingTable.capacity());
        System.out.printf("Load Factor: %.2f%n", routingTable.loadFactor());
        System.out.println("Route for 192.168.1.10 -> " + routingTable.get("192.168.1.10"));

        routingTable.remove("192.168.1.10");
        System.out.println("After removal, contains 192.168.1.10? " + routingTable.containsKey("192.168.1.10"));
        System.out.println("\n=== 2. Testing BloomFilter (Malicious IP Firewall) ===");
        BloomFilter<String> firewallFilter = new BloomFilter<>(1000, 0.01);
        System.out.println("Allocated Memory: " + firewallFilter.getBitArraySize() + " bits ("
                + (firewallFilter.getBitArraySize() / 8) + " bytes) | Hash Functions (k): "
                + firewallFilter.getNumHashFunctions());

        for (int i = 0; i < 1000; i++) {
            firewallFilter.add("10.0.0." + i);
        }
        System.out.println("Is blocked IP 10.0.0.42 detected? " + firewallFilter.mightContain("10.0.0.42"));
        int falsePositives = 0;
        int testQueries = 10000;
        for (int i = 0; i < testQueries; i++) {
            if (firewallFilter.mightContain("172.16.0." + i)) {
                falsePositives++;
            }
        }
        System.out.printf("Empirical False Positive Rate: %.2f%% (Theoretical: %.2f%%)%n",
                (falsePositives * 100.0) / testQueries,
                firewallFilter.estimatedFalsePositiveRate() * 100.0);
    }
}