
import src.Data;
import src.HashTable;

public class Main {
    public static void main(String[] args) {
        Data[] input_values = {new Data("aaa", 32), new Data("Feijao", 2)};
        HashTable extensibleHashTable = new HashTable(2);
        for(Data value : input_values){
            extensibleHashTable.insert(value);
        }
        System.out.println(extensibleHashTable.search("a"));
    }
}
