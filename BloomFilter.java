import java.nio.charset.StandardCharsets;
import java.util.BitSet;

public class BloomFilter<T> {

    private final BitSet bitSet;
    private final int bitArraySize;
    private final int numHashFunctions;
    private int insertedElements;
    public BloomFilter(int expectedElements, double falsePositiveRate) {
        if (expectedElements <= 0 || falsePositiveRate <= 0.0 || falsePositiveRate >= 1.0) {
            throw new IllegalArgumentException("Invalid expected elements or false positive rate");
        }
        this.bitArraySize = (int) Math.ceil(-(expectedElements * Math.log(falsePositiveRate)) / Math.pow(Math.log(2), 2));
        this.numHashFunctions = Math.max(1, (int) Math.round(((double) bitArraySize / expectedElements) * Math.log(2)));
        this.bitSet = new BitSet(bitArraySize);
        this.insertedElements = 0;
    }
    public void add(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not supported");
        }
        byte[] bytes = element.toString().getBytes(StandardCharsets.UTF_8);
        int hash1 = fnv1aHash(bytes);
        int hash2 = murmurMixHash(bytes);

        for (int i = 0; i < numHashFunctions; i++) {
            int combinedHash = hash1 + i * hash2;
            int bitIndex = (combinedHash & 0x7FFFFFFF) % bitArraySize;
            bitSet.set(bitIndex);
        }
        insertedElements++;
    }
    public boolean mightContain(T element) {
        if (element == null) {
            return false;
        }
        byte[] bytes = element.toString().getBytes(StandardCharsets.UTF_8);
        int hash1 = fnv1aHash(bytes);
        int hash2 = murmurMixHash(bytes);

        for (int i = 0; i < numHashFunctions; i++) {
            int combinedHash = hash1 + i * hash2;
            int bitIndex = (combinedHash & 0x7FFFFFFF) % bitArraySize;
            if (!bitSet.get(bitIndex)) {
                return false;
            }
        }
        return true;
    }
    private int fnv1aHash(byte[] data) {
        int hash = 0x811c9dc5;
        for (byte b : data) {
            hash ^= (b & 0xff);
            hash *= 0x01000193;
        }
        return hash;
    }
    private int murmurMixHash(byte[] data) {
        int h = 0x9747b28c;
        for (byte b : data) {
            int k = b & 0xff;
            k *= 0xcc9e2d51;
            k = Integer.rotateLeft(k, 15);
            k *= 0x1b873593;
            h ^= k;
            h = Integer.rotateLeft(h, 13);
            h = h * 5 + 0xe6546b64;
        }
        h ^= data.length;
        h ^= (h >>> 16);
        h *= 0x85ebca6b;
        h ^= (h >>> 13);
        h *= 0xc2b2ae35;
        h ^= (h >>> 16);
        return h;
    }

    public int getBitArraySize() {
        return bitArraySize;
    }

    public int getNumHashFunctions() {
        return numHashFunctions;
    }

    public double estimatedFalsePositiveRate() {
        return Math.pow(1 - Math.exp((double) -numHashFunctions * insertedElements / bitArraySize), numHashFunctions);
    }
}