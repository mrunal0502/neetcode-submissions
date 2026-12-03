class Solution {

    public String encode(List<String> strs) {

       StringBuilder sb = new StringBuilder();

       for(String str : strs){
           int len = str.length();
          sb.append(len).append('#').append(str);
       }

       return sb.toString();
         
    }

    public List<String> decode(String str) {
         List<String> list = new ArrayList<>();
         int size = str.length();

         for(int i=0; i<size;){
            int j = i;

            while(str.charAt(j)!='#'){
                j++;
            }

            int len = Integer.parseInt(str.substring(i,j));

            String word = str.substring(j+1, j+1+len);

            list.add(word);

            i = j+1+len;

         }

         return list;
    }
}
