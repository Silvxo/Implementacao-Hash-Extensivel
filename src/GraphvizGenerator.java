package src;

import java.util.HashSet;
import java.util.Set;

public class GraphvizGenerator {

    public static String generateDot(HashTable table) {
        System.out.println("GENERATING_DOT");
        System.out.println("--- Generating DOT content... ---");
        int globalDepth = table.getGlobalDepth();
        var directory = table.getDirectory();

        StringBuilder sb = new StringBuilder();
        sb.append("digraph G {\n");
        sb.append("  graph [ranksep=2.0, splines=line, nodesep=0.5];\n"); 
        sb.append("  node [shape=record, fontname=\"Arial\"];\n");
        sb.append("  rankdir=LR;\n\n");
        sb.append("  label=\"Global Depth: " + globalDepth + "\";\n");
        sb.append("  labelloc=\"t\";\n\n");

        // Directory
        sb.append("  directory [label=\"");
        for (int i = 0; i < directory.size(); i++) {
            String binary = String.format("%" + globalDepth + "s", Integer.toBinaryString(i)).replace(' ', '0');
            sb.append("<f" + i + "> " + binary + (i == directory.size() - 1 ? "" : " | "));
        }
        sb.append("\"];\n\n");

        // Buckets
        Set<Integer> visitedBuckets = new HashSet<>();
        for (int i = 0; i < directory.size(); i++) {
            Bucket b = directory.get(i);
            int bucketHash = System.identityHashCode(b);

            if (!visitedBuckets.contains(bucketHash)) {
                StringBuilder label = new StringBuilder();
                label.append(String.format("LD: %d", b.getLocalDepth()));
                
                for (int j = 0; j < table.getBucketCapacity(); j++) {
                    Data d = b.getData(j);
                    if (d == null) {
                        label.append("|  ");
                    } else {
                        label.append("| " + d.getKey() + " -\\> " + d.getValue());
                    }
                }
                
                sb.append("  bucket_" + bucketHash + " [label=\"" + label.toString() + "\"];\n");
                visitedBuckets.add(bucketHash);
            }
            sb.append("  directory:f" + i + " -> bucket_" + bucketHash + ";\n");
        }

        sb.append("}");
        return sb.toString();
    }
}