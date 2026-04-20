
import src.Data;
import src.HashTable;

public class Main {
    public static void main(String[] args) {
        Data[] input_values = {new Data("aaa", 32), 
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
                            // new Data("Feijaoz", 10),
                            // new Data("Feijaoza", 10),
                            // new Data("Feijaozo", 10)    
                        };
        HashTable extensibleHashTable = new HashTable(2);
        for(Data value : input_values){
            extensibleHashTable.insert(value);
        }
        extensibleHashTable.printDirectories();

        extensibleHashTable.delete("aaa");
        extensibleHashTable.delete("Feijao");
        extensibleHashTable.delete("Bergamotaw");
        extensibleHashTable.delete("aaa");
        extensibleHashTable.delete("Bergamota");
        extensibleHashTable.delete("Batata");
        


        extensibleHashTable.printDirectories();


    }
}
