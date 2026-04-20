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
        String index = binaryKey.substring(binaryKey.length() - globalDepth, binaryKey.length());
        Bucket targetBucket = directory.get(Integer.parseInt(index, 2));
        if(targetBucket.insert(data)){
            return true;
        }
        if(targetBucket.getLocalDepth() == globalDepth) increaseGlobalDepth();
        splitBucket(targetBucket, data);
        return true;
    }

    public int search(String key){
        String binaryKey = utils.stringToBinary(key);
        String index = binaryKey.substring(binaryKey.length() - globalDepth, binaryKey.length());
        Bucket targetBucket = directory.get(Integer.parseInt(index, 2));
        return targetBucket.search(key);
    }

    public boolean delete(String key){
        String binaryKey = utils.stringToBinary(key);
        String index = binaryKey.substring(binaryKey.length() - globalDepth, binaryKey.length());
        Bucket targetBucket = directory.get(Integer.parseInt(index, 2));
        targetBucket.delete(key);
        if(targetBucket.isEmpty()){
            fuseBuckets(index);
        }
        return true;
    }

    public void fuseBuckets(String directoryIndex){
        String previousIndex = directoryIndex;
        if(directoryIndex.charAt(0) == '1'){
            directoryIndex = String.format("%c%s", '0', directoryIndex.substring(1, directoryIndex.length()));
        } else {
            directoryIndex = String.format("%c%s", '1', directoryIndex.substring(1, directoryIndex.length()));
        }
        //reassign directory to new bucket
        Bucket bucket = directory.get(Integer.parseInt(directoryIndex, 2));
        int previousLocalDepth = bucket.getLocalDepth();
        bucket.setLocalDepth(previousLocalDepth - 1);
        System.out.println(String.format("PREVIOU LOCAL DEPTH: %d | NEW LOCAL DEPTH: $d", previousLocalDepth, bucket.getLocalDepth()));
        directory.set(Integer.parseInt(previousIndex, 2), bucket);
    }

    public void splitBucket(Bucket bucketToSplit, Data newData){
        Data[] stored_data = new Data[this.bucketCapacity+1];
        for(int i = 0; i < bucketCapacity; i++){
            stored_data[i] = bucketToSplit.getData(i);
        }
        stored_data[bucketCapacity] = newData;
        for(int i = 0; i < bucketCapacity + 1; i++){
            String binaryKey = stored_data[i].getBinaryKey();
            String index = binaryKey.substring(binaryKey.length() - globalDepth, binaryKey.length());
            registerNewBucket(index);
        }
        for(int i = 0; i < bucketCapacity + 1; i++){
            insert(stored_data[i]);
        }
    }

    public void registerNewBucket(String directoryIndex){
        directory.set(Integer.parseInt(directoryIndex, 2), new Bucket(bucketCapacity, globalDepth));
    }

    public void increaseGlobalDepth(){
        globalDepth++;
        ArrayList<Bucket> newDirectory = new ArrayList<Bucket>();
        for(int i = 0; i < Math.pow(2, globalDepth); i++){
            //Utiliza o index antigo para apontar os diretórios para os buckets ainda não splitados
            String fullIndex = String.format("%" + globalDepth + "s", Integer.toBinaryString(i)).replace(' ', '0');
            int index = Integer.parseInt(fullIndex.substring(fullIndex.length() - (globalDepth - 1), fullIndex.length()), 2);
            newDirectory.add(directory.get(index));
        }
        directory = newDirectory;
    }

    public void printDirectories(){
        System.out.print(" === PRINTING CURRENT TABLE DIRECTORIES ===\n");
        Bucket tempBucket = new Bucket(0, 0);
        for(int i = 0; i < Math.pow(2, globalDepth); i++){
            System.out.print(String.format("directory index: %s\n", Integer.toBinaryString(i)));
            if(tempBucket == directory.get(i)){
                System.out.print("- Pointing to same bucket as above\n");
                continue;
            }
            tempBucket = directory.get(i);
            for(int j = 0; j < bucketCapacity; j++){
                Data data = tempBucket.getData(j);
                if(data == null){
                    System.out.print("- null\n");
                    continue;
                }
                System.out.print(String.format("- Key: %s | Value: %d\n", data.getKey(), data.getValue()));
            }
        }
        System.out.print(" ==========================================\n");
    }

    public int getGlobalDepth(){
        return this.globalDepth;
    }

    public ArrayList<Bucket> getDirectory(){
        return this.directory;
    }

    public int getBucketCapacity(){
        return this.bucketCapacity;
    }
}