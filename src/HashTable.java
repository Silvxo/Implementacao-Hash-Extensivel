package src;
import java.util.ArrayList;

public class HashTable {
    private int globalDepth;
    private int bucketCapacity;
    private ArrayList<Bucket> directory;
    private Utils utils;

    public HashTable(int bucketCapacity) {
        this.globalDepth = 1;  
        this.bucketCapacity = bucketCapacity;
        this.directory = new ArrayList<>();
        this.utils = new Utils();

        for (int i = 0; i < 2; i++) {
            directory.add(new Bucket(bucketCapacity, 1));
        }
    }

    public boolean insert(Data data){
        String binaryKey = data.getBinaryKey();
        String index = binaryKey.substring(binaryKey.length() - 1, binaryKey.length() - (globalDepth - 1));
        System.out.println(index);
        Bucket targetBucket = directory.get(Integer.parseInt(index));
        targetBucket.insert(data);
        return true;
    }

    public int search(String key){
        String binaryKey = utils.stringToBinary(key);
        String index = binaryKey.substring(binaryKey.length() - 1, binaryKey.length() - (globalDepth - 1));
        Bucket targetBucket = directory.get(Integer.parseInt(index));
        return targetBucket.search(key);
    }
}