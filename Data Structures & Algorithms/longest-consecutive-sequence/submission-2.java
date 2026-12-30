class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int answer = 1; 
        if (nums.length == 0){
            return 0;
        }
        for (int num : nums) {
            set.add(num);
}

        for (int num : set) {
            if (!set.contains(num - 1)){
                int count = 1; 
                while (set.contains(count + num)){
                    count++;
                }
                answer = Math.max(answer, count);
            }
}
        return answer; 
    }
}
