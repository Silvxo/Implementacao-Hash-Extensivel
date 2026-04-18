package src;

public class Data {
    private String key;
    private int value;
    
    public Data(String key, int value){
        this.key = key;
        this.value = value;
    }

    String getKey(){
        return this.key;
    }

    String getBinaryKey(){
        int sum = 0;
        for(int i = 0; i < key.length(); i++){
            sum += key.charAt(i);
        }
        return Integer.toBinaryString(sum);
    }

    int getNumeralKey(){
        int sum = 0;
        for(int i = 0; i < key.length(); i++){
            sum += key.charAt(i);
        }
        return sum;
    }

    int getValue(){
        return this.value;
    }

    void setValue(int value){
        this.value = value;
    }
}
