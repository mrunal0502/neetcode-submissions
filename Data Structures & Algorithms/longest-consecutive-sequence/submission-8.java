class Solution {
    public int longestConsecutive(int[] nums) {
      
        int maxCount = 0;

        int n = nums.length;

        HashSet<Integer> set = new HashSet<>();

        for(int no : nums) set.add(no);

        for(int no : set){

           int count = 0;
           
           if(!set.contains(no-1)){
                while(set.contains(no)){
                count++;
                no++;
               }
           }
              
           maxCount = Math.max(count, maxCount);

        }

        return maxCount;
    }
}
