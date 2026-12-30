class Solution {
    public int minimumRecolors(String blocks, int k) {
        int left = 0;
        int white = 0; 
        int total = 10000;
        for (int right = 0; right < blocks.length(); right++){
            if (blocks.charAt(right) == 'W'){
                white++; 
            }
            if (right >= k){
                if (blocks.charAt(left) == 'W'){
                    white--; 
                }
                left++; 
            }
            if (right - left == k - 1){
            total = Math.min(total, white);
            }
        }
        return total; 
    }
}