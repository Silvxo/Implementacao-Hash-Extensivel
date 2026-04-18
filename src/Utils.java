package src;

public class Utils {
    public Utils(){}

    String stringToBinary(String input){
        int sum = 0;
        for(int i = 0; i < input.length(); i++){
            sum += input.charAt(i);
        }
        return Integer.toBinaryString(sum);
    }

    int stringToInt(String input){
        int sum = 0;
        for(int i = 0; i < input.length(); i++){
            sum += input.charAt(i);
        }
        return sum;
    }
}
