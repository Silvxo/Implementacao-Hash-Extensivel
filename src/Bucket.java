package src;

public class Bucket {
    private int localDepth;
    private int capacity;
    private Data[] bucketData;
    private int count;
    private Utils utils;

    public Bucket(int capacity, int localDepth) {
        this.capacity = capacity;
        this.localDepth = localDepth;
        this.bucketData = new Data[capacity];
        this.count = 0;
        this.utils = new Utils();
    }
    
    public boolean insert(Data data) {
        int index = data.getNumeralKey() % this.capacity;
        int startIndex = index;
        do {
            if (bucketData[index] == null) {
                bucketData[index] = data;
                count++;
                return true; 
            }

            if (bucketData[index].getKey().equals(data.getKey())) {
                bucketData[index].setValue(data.getValue());
                return true;
            }

            index = (index + 1) % capacity;
        } while (index != startIndex); 
        return false;
    }

    public int search(String key){
        int index = utils.stringToInt(key) % this.capacity;
        int startIndex = index;
        do {
            if (bucketData[index] != null){
                if(bucketData[index].getKey().equals(key)) {
                    return bucketData[index].getValue();
                }
            }
            index = (index + 1) % capacity;
        } while (index != startIndex); 
        return -1;
    }

    public boolean delete(String key){
        int index = utils.stringToInt(key) % this.capacity;
        int startIndex = index;
        do {
            if (bucketData[index] != null){
                if(bucketData[index].getKey().equals(key)) {
                    bucketData[index] = null;
                    return true;
                }
            }
            index = (index + 1) % capacity;
        } while (index != startIndex); 
        return false;
    }

    public int getLocalDepth(){
        return localDepth;
    }

    public void setLocalDepth(int localDepth){
        this.localDepth = localDepth;
    }

    public Data getData(int index){
        if(bucketData[index] == null){
            return null;
        }
        return bucketData[index];
    }

    public boolean isEmpty(){
        int index = 0;
        int startIndex = index;
        do {
            if (bucketData[index] != null){
                return false;
            }
            index = (index + 1) % capacity;
        } while (index != startIndex); 
        return true;
    }
}