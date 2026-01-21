import java.util.*;

// Node for Huffman Tree
class HuffmanNode {
    int freq;
    char ch;
    HuffmanNode left, right;
    HuffmanNode(char c, int f) { ch = c; freq = f; }
    HuffmanNode(int f, HuffmanNode l, HuffmanNode r) {
        ch = '\0'; freq = f; left = l; right = r;
    }
}

// Comparator for PriorityQueue (min-heap by frequency)
class MyComparator implements Comparator<HuffmanNode> {
    public int compare(HuffmanNode x, HuffmanNode y) {
        return x.freq - y.freq;
    }
}

public class Huffman {
    // Build and return the Huffman tree root
    public static HuffmanNode buildTree(char[] charArray, int[] freqArray) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>(charArray.length, new MyComparator());
        for (int i = 0; i < charArray.length; i++)
            pq.add(new HuffmanNode(charArray[i], freqArray[i]));

        while (pq.size() > 1) {
            HuffmanNode x = pq.poll();
            HuffmanNode y = pq.poll();
            pq.add(new HuffmanNode(x.freq + y.freq, x, y));
        }
        return pq.poll(); // root
    }

    // Recursively generate codes from the tree
    public static void printCodes(HuffmanNode root, String s) {
        if (root.left == null && root.right == null && root.ch != '\0') {
            System.out.println(root.ch + ": " + s);
            return;
        }
        printCodes(root.left, s + "0");
        printCodes(root.right, s + "1");
    }

    public static void main(String[] args) {
        String text = "aabbbc";
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.toCharArray()) freq.put(c, freq.getOrDefault(c, 0) + 1);

        char[] chars = new char[freq.size()];
        int[] freqs = new int[freq.size()];
        int idx = 0;
        for (var e : freq.entrySet()) {
            chars[idx] = e.getKey();
            freqs[idx++] = e.getValue();
        }

        HuffmanNode root = buildTree(chars, freqs);
        System.out.println("Huffman Codes:");
        printCodes(root, "");
    }
}
