public class Main {
    public static void main(String[] args) {
        String message = "ALGORITHMS AND CRYPTOGRAPHY IN NETWORK PROTOCOLS";

        HuffmanCoding huffman = new HuffmanCoding();
        huffman.build(message);

        String encoded = huffman.encode(message);
        String decoded = huffman.decode(encoded);

        int originalBits = message.length() * 8;
        int compressedBits = encoded.length();
        double compressionRatio = (1.0 - (double) compressedBits / originalBits) * 100;

        System.out.println("Huffman Code Table: " + huffman.getCodes());
        System.out.println("\nOriginal Size: " + originalBits + " bits");
        System.out.println("Compressed Size: " + compressedBits + " bits");
        System.out.printf("Space Saved: %.2f%%%n", compressionRatio);
        System.out.println("Decoded Matches Original? " + message.equals(decoded));
    }
}