
import java.util.*;

class Solution {

    int[] parent;
    int[] size;

    // Find operation
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union operation
    void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        // Union by size
        if (size[rootA] < size[rootB]) {
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        } else {
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];
        size = new int[n];

        // Initially every index is its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Connect indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Group indices according to their root
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            map.putIfAbsent(root, new ArrayList<>());

            map.get(root).add(i);
        }

        char[] answer = s.toCharArray();

        // Sort characters inside every component
        for (List<Integer> indices : map.values()) {

            List<Character> chars = new ArrayList<>();

            for (int index : indices) {
                chars.add(s.charAt(index));
            }

            Collections.sort(chars);

            // Put smallest characters at smallest indices
            for (int i = 0; i < indices.size(); i++) {
                answer[indices.get(i)] = chars.get(i);
            }
        }

        return new String(answer);
    }
}
