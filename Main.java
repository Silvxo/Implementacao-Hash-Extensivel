
import src.Data;
import src.HashTable;

public class Main {
    public static void main(String[] args) {
        Data[] input_values = {new Data("aaa", 32), 
                            new Data("Feijao", 2),
                            new Data("Batata", 1),
                            new Data("Bergamota", 23),
                            new Data("Bergamotaw", 24),
                            new Data("Feijaoz", 10),
                            new Data("Feijaoza", 10),
                            new Data("Feijaozo", 10)    
                        };
        HashTable extensibleHashTable = new HashTable(2);
        for(Data value : input_values){
            extensibleHashTable.insert(value);
        }
        extensibleHashTable.printDirectories();

        System.out.println(extensibleHashTable.search("Bergamota"));
        System.out.println(extensibleHashTable.search("Batata"));

        extensibleHashTable.delete("Bergamota");
        System.out.println(extensibleHashTable.search("Bergamota"));

    }
}
