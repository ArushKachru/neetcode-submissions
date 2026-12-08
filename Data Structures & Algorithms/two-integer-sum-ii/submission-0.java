class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        int[] list = new int[2];
        while (left < right){
            int numb = numbers[right] + numbers[left];
            if (numb > target){
                right--;
            }
            else if (numb == target){
                list[0] = left + 1;
                list[1] = right + 1;
                return list; 
            }
            else{
                left++;
            }

        }
        return new int[0];
    }
}
