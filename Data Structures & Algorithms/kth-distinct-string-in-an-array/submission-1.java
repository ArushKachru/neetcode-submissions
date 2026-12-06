class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < arr.length ; i++){
                if (map.containsKey(arr[i])){
                    map.put(arr[i], map.getOrDefault(arr[i], 0) + 1); 
        }
        else{
            map.put(arr[i], 1);
        }
        }
        for (String word : arr) {
            if (map.get(word) == 1) {
            list.add(word);
    }
}
        
        if (list.size() < k) {
            return "";
}
        String name = list.get(k - 1);
        return name;
    }
}