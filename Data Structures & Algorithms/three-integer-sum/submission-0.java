class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        ArrayList<List<Integer>> answer = new ArrayList<>();
        Arrays.sort(nums);
    for (int i = 0; i < nums.length; i++){
        int right = nums.length - 1; 
        int left = i + 1; 

        while (left < right){
            int number = nums[left] + nums[right] + nums[i];
            if (number == 0){
                List<Integer> nu = Arrays.asList(nums[i], nums[left], nums[right]);
                if (!answer.contains(nu)) {
                    answer.add(nu);
                }
                right--;
                left++;
            }
            else if (number < 0){
                left++;
            }
            else{
                right--;
            }
        }
    }
    return answer;        
    }
}
