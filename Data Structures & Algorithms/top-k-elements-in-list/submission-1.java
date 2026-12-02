class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int no : nums){
           
           map.put(no,map.getOrDefault(no,0)+1);
        }

List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());

       list.sort((a,b)->b.getValue() - a.getValue());

       int i = 0;
       int [] arr = new int[k];

       for(Map.Entry<Integer, Integer> entry : list){
           if(i==k) break;

           arr[i++] = entry.getKey();
       }
       
       return arr;

    }
}
