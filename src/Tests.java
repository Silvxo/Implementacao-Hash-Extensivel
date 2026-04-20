package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import src.GraphvizGenerator;

public class Tests {

    private HashTable hashTable;
    private String fileName;

    public Tests(int bucketCapacity, String fileName) {
        this.hashTable = new HashTable(bucketCapacity);
        this.fileName = fileName;
    }

    public void runTest(){
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(" ");
                String command = parts[0].toLowerCase();

                switch (command) {
                    case "insert":
                        if (parts.length >= 3) {
                            String key = parts[1];
                            int value = Integer.parseInt(parts[2]);
                            hashTable.insert(new Data(key, value));
                            System.out.println("Inserido: " + key);
                        }
                        break;

                    case "remove":
                        if (parts.length >= 2) {
                            String key = parts[1];
                            hashTable.delete(key);
                            System.out.println("Removido: " + key);
                        }
                        break;

                    case "search":
                        if (parts.length >= 2) {
                            String key = parts[1];
                            int value = hashTable.search(key);
                            System.out.println(String.format("Valor em %s: %d", key, value));
                        }
                        break;

                    default:
                        System.out.println("Comando desconhecido: " + command);
                        break;
                }
            }
            String dotContent = GraphvizGenerator.generateDot(hashTable);
            Files.write(Paths.get(String.format("%s_output.dot", fileName.substring(0, fileName.length() - 4))), dotContent.getBytes());
            System.out.println(String.format("%s_output.dot foi gerado com sucesso", fileName));

        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error ao ler integer: " + e.getMessage());
        }
    }
}