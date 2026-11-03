class Solution {
    public boolean isAnagram(String s, String t) {
 int n = s.length();
        int m = t.length();

        if(n!=m) return false;
        int [] arr = new int[26];

        for(char c : s.toCharArray()){
            arr[c-'a']++;
        }

        for(char c : t.toCharArray()){
            if(--arr[c-'a']<0) return false;
        }

        return true;

        // HashMap<Character, Integer> map = new HashMap<>();

        // for(char c : s.toCharArray()){
        //     map.put(c,map.getOrDefault(c,0)+1);
        // }

        // for(char c : t.toCharArray()){
        //     if(!map.containsKey(c)) return false;
        //     map.put(c,map.get(c)-1);
        //     if(map.get(c)==0) map.remove(c);
        // }

        // return map.size()==0;
    }
}
