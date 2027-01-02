class Solution {
    public String maximumOddBinaryNumber(String s) {
        String word = ""; 
        int count = 0;
        int zero = 0;
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) == '1'){
                count++; 
            }
        }
        for (int i = 0; i < count - 1; i++){
            word += "1";
        }
        zero = s.length() - count; 
        return word += "0".repeat(zero) + "1"; 

    }
}