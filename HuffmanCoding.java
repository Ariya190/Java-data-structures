import java.util.HashMap;
import java.util.Map;

public class HuffmanCoding {
    private static class HuffmanNode implements Comparable<HuffmanNode> {
      final char ch;
        final int frequency;
        final HuffmanNode left;
        final HuffmanNode right;

        public HuffmanNode(char ch, int frequency, HuffmanNode left, HuffmanNode right) {
            this.ch = ch;
            this.frequency = frequency;
            this.left = left;
            this.right = right;
        }
        boolean isLeaf() {
            return left == null && right == null;
        }

        @Override
        public int compareTo(HuffmanNode other) {
            return Integer.compare(this.frequency, other.frequency);
        }
    }
    private HuffmanNode root;
    private final Map<Character, String> huffmanCodes = new HashMap<>();
    public void build(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Input text cannot be null or empty");
        }
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : text.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        MyMinHeap<HuffmanNode> minHeap = new MyMinHeap<>();
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            minHeap.insert(new HuffmanNode(entry.getKey(), entry.getValue(), null, null));
        }
        while (minHeap.size() > 1) {
            HuffmanNode left = minHeap.extractMin();
            HuffmanNode right = minHeap.extractMin();
            HuffmanNode parent = new HuffmanNode('\0', left.frequency + right.frequency, left, right);
            minHeap.insert(parent);
        }
        this.root = minHeap.extractMin();
        huffmanCodes.clear();
        if (root.isLeaf()) {
            huffmanCodes.put(root.ch, "0");
        } else {
            generateHuffmanCodes(root, "");
        }
    }
    private void generateHuffmanCodes(HuffmanNode node, String code) {
        if (node == null) return;
        if (node.isLeaf()) {
            huffmanCodes.put(node.ch, code);
            return;
        }
        generateHuffmanCodes(node.left, code + "0");
        generateHuffmanCodes(node.right, code + "1");
    }
    public String encode(String text) {
        StringBuilder encoded = new StringBuilder();
        for (char c : text.toCharArray()) {
            encoded.append(huffmanCodes.get(c));
        }
        return encoded.toString();
    }
    public String decode(String encodedBits) {
        if (root == null || encodedBits == null || encodedBits.isEmpty()) {
            return "";
        }
        StringBuilder decoded = new StringBuilder();
        if (root.isLeaf()) {
            for (int i = 0; i < encodedBits.length(); i++) {
                decoded.append(root.ch);
            }
            return decoded.toString();
        }
        HuffmanNode current = root;
        for (char bit : encodedBits.toCharArray()) {
            current = (bit == '0') ? current.left : current.right;
            if (current.isLeaf()) {
                decoded.append(current.ch);
                current = root;
            }
        }
        return decoded.toString();
    }

    public Map<Character, String> getCodes() {
        return huffmanCodes;
    }
}
