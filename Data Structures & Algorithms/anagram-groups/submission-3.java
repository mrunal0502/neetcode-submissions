class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();
        if(strs.length==0) return list;
        HashMap<String, List<String>> map = new HashMap<>();
//TC = O(n * nlogn) SC : 0(n)
        for(String str : strs){
            char ch [] = str.toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);
            if (!map.containsKey(key)) {
    map.put(key, new ArrayList<>());
}

map.get(key).add(str);
            //String key = new String(Arrays.sort(str.toCharArray()));
            // List<String> l =  map.containsKey(key) ? map.get(key) : new ArrayList<>();
            //  l.add(str);
            //     map.put(key,l);
            // if(map.containsKey(key)){
            //     List<String> l = map.get(key);
            //     l.add(str);
            //     map.put(key,l);
            // }else{
            //     List<String> l = new ArrayList<>();
            //     l.add(str);
            //     map.put(key,l);
            // }
        }

        for (List<String> l : map.values()) {
            list.add(l);
        }

        return list;
    }
}
