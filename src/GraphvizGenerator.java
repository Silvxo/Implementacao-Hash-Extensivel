package src;

import java.util.HashSet;
import java.util.Set;

public class GraphvizGenerator {

    public static String generateDot(HashTable table) {
        int globalDepth = table.getGlobalDepth();
        var directory = table.getDirectory();

        StringBuilder sb = new StringBuilder();
        sb.append("digraph G {\n");
        // General Graph Settings
        sb.append("  graph [ranksep=2.0, splines=line, nodesep=0.5];\n"); // ranksep increases distance
        sb.append("  node [shape=record, fontname=\"Arial\"];\n");
        sb.append("  rankdir=LR;\n\n");

        // 1 & 2. Global depth above directories (as a label or a separate node)
        sb.append("  label=\"Global Depth: " + globalDepth + "\";\n");
        sb.append("  labelloc=\"t\";\n\n");

        // 1. Directory Node
        sb.append("  directory [label=\"");
        for (int i = 0; i < directory.size(); i++) {
            String binary = String.format("%" + globalDepth + "s", Integer.toBinaryString(i)).replace(' ', '0');
            sb.append("<f" + i + "> " + binary + (i == directory.size() - 1 ? "" : " | "));
        }
        sb.append("\"];\n\n");

        // 3. Generate Buckets (Removed "Local Depth" text, kept only the number)
        Set<Integer> visitedBuckets = new HashSet<>();
        for (int i = 0; i < directory.size(); i++) {
            Bucket b = directory.get(i);
            int bucketHash = System.identityHashCode(b);

            if (!visitedBuckets.contains(bucketHash)) {
                // Formatting bucket: Top cell is local depth, bottom cells are data
                sb.append("  bucket_" + bucketHash + " [label=\"{ " + b.getLocalDepth() + " | {");
                
                for (int j = 0; j < table.getBucketCapacity(); j++) {
                    Data d = b.getData(j);
                    String content = (d == null) ? "&nbsp;" : d.getKey();
                    sb.append(content + (j == table.getBucketCapacity() - 1 ? "" : " | "));
                }
                sb.append("}}\"];\n");
                visitedBuckets.add(bucketHash);
            }

            // 5. Connections (splines=line in graph header makes these straight)
            sb.append("  directory:f" + i + " -> bucket_" + bucketHash + ";\n");
        }

        sb.append("}");
        return sb.toString();
    }
}