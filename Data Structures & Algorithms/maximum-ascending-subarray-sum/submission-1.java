class Solution {
    
    public int maxAscendingSum(int[] nums) {
        int number = 0;
        ArrayList<Integer> maximum = new ArrayList<>();
        for(int i = 0; i < nums.length - 1; i++){
            number += nums[i]; 
            if (nums[i + 1] <= nums[i]){
                maximum.add(number);
                number = 0;
                System.out.println(number);
            }
        }
        number += nums[nums.length - 1]; 
        maximum.add(number);
        int max = Collections.max(maximum);
        return max;
    }
}