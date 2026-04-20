
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import src.Data;
import src.GraphvizGenerator;
import src.HashTable;

public class Main {
    public static void main(String[] args) {
        Data[] input_values = {
                            new Data("aaa", 32), 
                            new Data("Feijao", 2),
                            new Data("Batata", 1),
                            new Data("Bergamota", 23),
                            new Data("Bergamotawi", 24),
                            new Data("Bergamotawo", 24),
                            new Data("Bergamotawd", 24),
                            new Data("Bergamotawf", 24),
                            new Data("Bergamotaws", 24),
                            new Data("Bergamotaw2", 24),
                            new Data("Bergamotawq", 24), 
                        };
        HashTable extensibleHashTable = new HashTable(2);
        for(Data value : input_values){
            extensibleHashTable.insert(value);
        }

        String dotOutput = GraphvizGenerator.generateDot(extensibleHashTable);
        try {
            Files.write(Paths.get("hashtable.dot"), dotOutput.getBytes());
            System.out.println("File 'hashtable.dot' created successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
